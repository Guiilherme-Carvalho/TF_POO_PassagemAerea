import java.util.*;

public class PassagemService implements OperacoesPassagem{
    private List<Passagem> passagens;
    private List<Passagem> passagensPrimeiraClasse;
    private List<Passagem> passagensClasseEconomica;
    private List<Passagem> passagensClasseExecutiva;
    public SistemaPassagem sistema;
    public GerenciadorArquivos arquivos;

    public PassagemService(SistemaPassagem sistema, GerenciadorArquivos arquivos) {
        this.sistema = sistema;
        this.arquivos = arquivos;
        this.passagens = sistema.getPassagens();
        this.passagensPrimeiraClasse = new ArrayList<>();
        this.passagensClasseEconomica = new ArrayList<>();
        this.passagensClasseExecutiva = new ArrayList<>();
    }
@Override
public void cancelarPassagem(int id) {
   double taxaCancelamento = 0.2; // Exemplo de taxa de cancelamento de 20%
   List<Passagem> passagens = sistema.listarPassagens();
   boolean cancelada = passagens.stream()
       .filter(p -> p.getId() == id && !p.isCancelada())
       .findFirst()
       .map(p -> {
           double valorCancelamento = p.getValor() * taxaCancelamento;
           p.setStatus(StatusPassagem.CANCELADA);
           p.setValor(p.getValor() - valorCancelamento);
           System.out.println("Passagem cancelada. Valor do cancelamento: " + valorCancelamento);
           return true;
       })
       .orElse(false);
   if (!cancelada) {
       System.out.println("Passagem não encontrada ou já cancelada.");
}
}
@Override
public void confirmarPassagem(int id) {
    List<Passagem> passagens = sistema.listarPassagens();
    boolean confirmada = passagens.stream()
        .filter(p -> p.getId() == id && !p.isConfirmada() && !p.isCancelada())
        .findFirst()
        .map(p -> {
            p.setStatus(StatusPassagem.CONFIRMADA);
            System.out.println("Passagem confirmada para o voo " + p.getVoo().getNumeroVoo() + " para o passageiro " + p.getPassageiro().getNome());
            return true;
        })
        .orElse(false);
    if (!confirmada) {
        System.out.println("Passagem não encontrada, já confirmada ou cancelada.");
    }
}  
@Override     
public Passagem consultarPassagem(int id) {
    for (Passagem passagem : passagens) {
        if (passagem.getId() == id) {
            return passagem;
        }
    }
    return sistema.buscarPassagemPorId(id);
}
@Override
public List<Passagem> listarPassagensPorCpf(String cpf) {
    List<Passagem> resultado = new ArrayList<>();
    for (Passagem passagem : passagens) {
        if (passagem.getPassageiro() != null && passagem.getPassageiro().getCpf().equals(cpf)) {
            resultado.add(passagem);
        }
    }
    return resultado;
}

// Métodos
/*reservarPassagem(), cancelarPassagem(), confirmarPassagem(), consultarPassagem(), 
listarPassagensPorPassageiro(), calcularValorPassagem(), getSistema(), setSistema()
// Métodos adicionais  
aplicarTaxaClasse(double precoBase, ClasseVoo classe), validarPassageiro(Passageiro)*/

// Implementação do método exigido pela interface OperacoesPassagem
@Override
public void reservarPassagem(Passageiro passageiro, Voo voo, ClasseVoo classe) {
    // Verifica se já existe uma passagem reservada para o mesmo passageiro, voo e classe
    for (Passagem passagem : passagens) {
        if (passagem.getPassageiro().getCpf().equals(passageiro.getCpf()) &&
            passagem.getVoo().getNumeroVoo().equals(voo.getNumeroVoo()) &&
            passagem.getClasse() == classe &&
            passagem.getStatus() == StatusPassagem.RESERVADA) {
            System.out.println("Já existe uma passagem reservada para o voo " + voo.getNumeroVoo() + ", passageiro " + passageiro.getNome() + ", classe " + classe);
            return;
        }
    }

    // Cria nova passagem
    int novoId = sistema.gerarNovoId();
    double valor = voo.getPrecoBase();
    // Aplica taxa conforme classe
    if (classe == ClasseVoo.PRIMEIRA_CLASSE) {
        valor *= 1.5;
    } else if (classe == ClasseVoo.EXECUTIVA) {
        valor *= 1.3;
    }
    Passagem novaPassagem = new Passagem(novoId, passageiro, voo, classe, valor, StatusPassagem.RESERVADA);
    passagens.add(novaPassagem);
    voo.decrementarAssentos();
    System.out.println("Passagem reservada para o voo " + voo.getNumeroVoo() + ", passageiro " + passageiro.getNome() + ", classe " + classe);
    // Opcional: salvar em arquivo, atualizar sistema, etc.
    sistema.adicionarPassagem(novaPassagem);
    // arquivos.salvarPassagens(passagens); // descomente se necessário
    // Atualize listas específicas de classe se necessário
    if (classe == ClasseVoo.PRIMEIRA_CLASSE) {
        passagensPrimeiraClasse.add(novaPassagem);
    } else if (classe == ClasseVoo.EXECUTIVA) {
        passagensClasseExecutiva.add(novaPassagem);
    } else {
        passagensClasseEconomica.add(novaPassagem);
    }
}

public void calcularValorPassagem(Passagem passagem) {
    if (passagem.getClasse() == ClasseVoo.PRIMEIRA_CLASSE) {
        double valorComTaxa = passagem.getValor() * 1.5; // Exemplo de taxa de 50% para primeira classe
        passagem.setValor(valorComTaxa);
    } else if (passagem.getClasse() == ClasseVoo.EXECUTIVA) {
        double valorComTaxa = passagem.getValor() * 1.3; // Exemplo de taxa de 30% para classe executiva
        passagem.setValor(valorComTaxa);
    } else {
       System.out.println("Valor da passagem na classe econômica: " + passagem.getValor());
    }
}
public SistemaPassagem getSistema() {
    return sistema;
}
public void setSistema(SistemaPassagem sistema) {
    this.sistema = sistema;
}

public void validarPassageiro(Passageiro passageiro) {
    if (passageiro.getCpf() == null || passageiro.getCpf().isEmpty()) {
        throw new IllegalArgumentException("CPF do passageiro inválido.");
    }else {
        System.out.println("Passageiro válido: " + passageiro.getNome());
    }
}

public void aplicarTaxaClasse(double precoBase, ClasseVoo classe) {
    double valorFinal = precoBase;
    switch (classe) {
        case PRIMEIRA_CLASSE:
            valorFinal *= 1.5; 
            break;
        case EXECUTIVA:
            valorFinal *= 1.3; 
            break;
        case ECONOMICA:
            // Sem taxa adicional para a classe econômica
            break;
    }
    System.out.println("Valor final da passagem na classe " + classe + ": " + valorFinal);

}
}
