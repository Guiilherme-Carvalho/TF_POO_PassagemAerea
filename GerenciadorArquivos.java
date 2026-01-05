import java.util.*;

public class GerenciadorArquivos {
    // Atributos
private String arquivoPassagens;
private String arquivoVoos;
// Removido campo não utilizado: arquivoPassageiros
// Removido campo não utilizado: formatadorData

public GerenciadorArquivos(String arquivoPassagens, String arquivoVoos, String arquivoPassageiros) {
    this.arquivoPassagens = arquivoPassagens;
    this.arquivoVoos = arquivoVoos;
    // arquivoPassageiros e formatadorData removidos
}

public String getArquivoPassagens() {
    return arquivoPassagens;
}

public void setArquivoPassagens(String arquivoPassagens) {
    this.arquivoPassagens = arquivoPassagens;
}

public void salvarPassagens(String arquivo, List<Passagem> passagens) {
    if(passagens == null) {
        System.out.println("Nenhuma passagem para salvar.");
        return;
    }
    // Remove duplicatas antes de salvar
    List<Passagem> unicas = new ArrayList<>();
    for (Passagem nova : passagens) {
        boolean existe = false;
        for (Passagem p : unicas) {
            if (p.getId() == nova.getId() &&
                p.getPassageiro() != null && nova.getPassageiro() != null &&
                p.getPassageiro().getCpf().equals(nova.getPassageiro().getCpf()) &&
                p.getVoo() != null && nova.getVoo() != null &&
                p.getVoo().getNumeroVoo().equals(nova.getVoo().getNumeroVoo()) &&
                p.getClasse() == nova.getClasse()) {
                existe = true;
                break;
            }
        }
        if (!existe) {
            unicas.add(nova);
        }
    }
    try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(arquivo))) {
        writer.println("id,nome,cpf,numeroVoo,origem,destino,dataHora,classe,valor,status");
        for (Passagem passagem : unicas) {
            Passageiro p = passagem.getPassageiro();
            Voo v = passagem.getVoo();
            writer.printf("%d,%s,%s,%s,%s,%s,%s,%s,%.2f,%s\n",
                passagem.getId(),
                p != null ? p.getNome() : "",
                p != null ? p.getCpf() : "",
                v != null ? v.getNumeroVoo() : "",
                v != null ? v.getOrigem() : "",
                v != null ? v.getDestino() : "",
                v != null ? v.getDataHora().toString() : "",
                passagem.getClasse() != null ? passagem.getClasse().name() : "",
                passagem.getValor(),
                passagem.getStatus() != null ? passagem.getStatus().name() : ""
            );
        }
    } catch (Exception e) {
        System.out.println("Erro ao salvar passagens: " + e.getMessage());
    }
}

public List<Passagem> carregarPassagens(String arquivo) {
    List<Passagem> passagensCarregadas = new ArrayList<>();
    try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(arquivo))) {
        String linha = br.readLine(); // cabeçalho
        while ((linha = br.readLine()) != null) {
            String[] partes = linha.split(",");
            if (partes.length >= 10) {
                int id = Integer.parseInt(partes[0]);
                Passageiro passageiro = new Passageiro();
                passageiro.setNome(partes[1]);
                passageiro.setCpf(partes[2]);
                String numeroVoo = partes[3];
                String origem = partes[4];
                String destino = partes[5];
                java.time.LocalDateTime dataHora = java.time.LocalDateTime.parse(partes[6]);
                Voo voo = new Voo(numeroVoo, origem, destino, dataHora, 0, 0);
                ClasseVoo classe = ClasseVoo.valueOf(partes[7]);
                double valor = Double.parseDouble(partes[8]);
                StatusPassagem status = StatusPassagem.valueOf(partes[9]);
                passagensCarregadas.add(new Passagem(id, passageiro, voo, classe, valor, status));
            }
        }
    } catch (Exception e) {
        System.out.println("Erro ao carregar passagens: " + e.getMessage());
    }
    return passagensCarregadas;
}

public void salvarVoos(String arquivo, List<Voo> voos) {
    if (voos == null || voos.isEmpty()) {
        System.out.println("Nenhum voo para salvar.");
        return;
    }
    try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(arquivo))) {
        writer.println("numeroVoo,origem,destino,dataHora,assentosDisponiveis,precoBase");
        for (Voo voo : voos) {
            writer.printf("%s,%s,%s,%s,%d,%.2f\n",
                voo.getNumeroVoo(),
                voo.getOrigem(),
                voo.getDestino(),
                voo.getDataHora().toString(),
                voo.getAssentosDisponiveis(),
                voo.getPrecoBase()
            );
        }
    } catch (Exception e) {
        System.out.println("Erro ao salvar voos: " + e.getMessage());
    }
}

public List<Voo> carregarVoos(String arquivo) {
    List<Voo> voosCarregados = new ArrayList<>();
    try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(arquivo))) {
        String linha = br.readLine(); // cabeçalho
        while ((linha = br.readLine()) != null) {
            String[] partes = linha.split(",");
            if (partes.length == 6) {
                String numeroVoo = partes[0];
                String origem = partes[1];
                String destino = partes[2];
                java.time.LocalDateTime dataHora = java.time.LocalDateTime.parse(partes[3]);
                int assentosDisponiveis = Integer.parseInt(partes[4]);
                double precoBase = Double.parseDouble(partes[5]);
                voosCarregados.add(new Voo(numeroVoo, origem, destino, dataHora, assentosDisponiveis, precoBase));
            }
        }
    } catch (Exception e) {
        System.out.println("Erro ao carregar voos: " + e.getMessage());
    }
    return voosCarregados;
}

public void salvarDados(SistemaPassagem sistema) {
    String [] DadosSalvos = {arquivoPassagens, arquivoVoos};
    salvarPassagens(DadosSalvos[0], sistema.getPassagens());
    salvarVoos(DadosSalvos[1], sistema.listarVoos());
}

public void carregarDados(SistemaPassagem sistema) {
    String [] DadosCarregados = {arquivoPassagens, arquivoVoos};
    List<Passagem> passagensCarregadas = carregarPassagens(DadosCarregados[0]);
    for (Passagem passagem : passagensCarregadas) {
        sistema.adicionarPassagem(passagem);
    }
    List<Voo> voosCarregados = carregarVoos(DadosCarregados[1]);
    for (Voo voo : voosCarregados) {
        sistema.adicionarVoo(voo);
    }
}
// Métodos
/*salvarPassagens(), carregarPassagens(), salvarVoos(), carregarVoos(), 
salvarDados(), carregarDados(), getArquivoPassagens(), setArquivoPassagens()*/
}
