import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class SistemaPassagem {
    // Atributos
private List<Passagem> passagens;
private Map<String, Voo> voos;
private Queue<Passagem> filaEspera;
private Set<String> cpfsCadastrados;
private int proximoIdPassagem;

public SistemaPassagem() {
    this.passagens = new java.util.ArrayList<>();
    this.voos = new java.util.HashMap<>();
    this.filaEspera = new java.util.LinkedList<>();
    this.cpfsCadastrados = new java.util.HashSet<>();
    this.proximoIdPassagem = 1;
}

public int gerarNovoId() {
    return proximoIdPassagem++;
}

public void adicionarPassagem(Passagem passagem) {
    // Evita duplicidade: só adiciona se não existir igual (mesmo id, cpf, voo e classe)
    for (Passagem p : passagens) {
        if (p.getId() == passagem.getId() &&
            p.getPassageiro() != null && passagem.getPassageiro() != null &&
            p.getPassageiro().getCpf().equals(passagem.getPassageiro().getCpf()) &&
            p.getVoo() != null && passagem.getVoo() != null &&
            p.getVoo().getNumeroVoo().equals(passagem.getVoo().getNumeroVoo()) &&
            p.getClasse() == passagem.getClasse()) {
            return;
        }
    }
    passagens.add(passagem);
}
public void removerPassagem(Passagem passagem) {
    passagens.remove(passagem);
}
public Passagem buscarPassagemPorId(int id) {
    for (Passagem passagem : passagens) {
        if (passagem.getId() == id) {
            return passagem;
        }else {
            System.out.println("Passagem não encontrada.");
        }  
    }
    return null;
}

public List<Passagem> listarPassagens() {
    return passagens;
}

public void adicionarVoo(Voo voo) {
    voos.put(voo.getNumeroVoo(), voo);
}

public Voo buscarVooPorNumero(String numeroVoo) {
    return voos.get(numeroVoo);
}

public List<Voo> listarVoos() {
    return List.copyOf(voos.values());
}
public void adicionarFilaEspera(Passagem passagem) {
    filaEspera.add(passagem);
}
public Passagem proximoFilaEspera() {
    int proximoNaFila = 0;
    for (Passagem passagem : filaEspera) {
        if (proximoNaFila == 0) {
            return passagem;
        }
        proximoNaFila++;
    }
    return null;
}

public List<Passagem> getPassagens() {
    return passagens;
}
public void setPassagens(List<Passagem> passagens) {
    this.passagens = passagens;
}

public void listarVoosDisponiveis() {
    for (Voo voo : voos.values()) {
        if (voo.getAssentosDisponiveis() > 0) {
            System.out.println("Voo disponível: " + voo.getNumeroVoo());
        }
    }
}

public boolean verificarAssentosDisponiveis(Voo voo) {
    for (Voo v : voos.values()) {
        if (v.getNumeroVoo().equals(voo.getNumeroVoo())) {
            return v.getAssentosDisponiveis() > 0;
        }
    }
    return false;
}
public int getProximoIdPassagem() {
    return proximoIdPassagem;
}
public Set<String> getCpfsCadastrados() {
    return cpfsCadastrados;
}
// Métodos
/*adicionarPassagem(), removerPassagem(), buscarPassagemPorId(), listarPassagens(), 
adicionarVoo(), buscarVooPorNumero(), listarVoos(), adicionarFilaEspera(), 
proximoFilaEspera(), gerarNovoId(), getPassagens(), setPassagens()
// Métodos adicionais
listarVoosDisponiveis(), verificarAssentosDisponiveis(Voo), 
getProximoIdPassagem(), getCpfsCadastrados()*/
}
