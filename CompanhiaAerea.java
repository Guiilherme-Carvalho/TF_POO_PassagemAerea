import java.util.List;

public class CompanhiaAerea {
    // Atributos
    private String nome;
    private String codigoIATA;
    private List<Voo> voosOperados;

    // Métodos
    /*adicionarVoo(), removerVoo(), buscarVooPorNumero(), listarVoos(), 
    getNome(), setNome(), getCodigoIATA(), setCodigoIATA(), 
    getVoosOperados(), setVoosOperados()*/

    public CompanhiaAerea(String nome, String codigoIATA) {
        this.nome = nome;
        this.codigoIATA = codigoIATA;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCodigoIATA() {
        return codigoIATA;
    }
    public void setCodigoIATA(String codigoIATA) {
        this.codigoIATA = codigoIATA;
}
    public List<Voo> getVoosOperados() {
        return voosOperados;
    }
    public void setVoosOperados(List<Voo> voosOperados) {
        this.voosOperados = voosOperados;
    }

public void adicionarVoo(Voo voo) {
        voosOperados.add(voo);
    }

    public void removerVoo(Voo voo) {
        voosOperados.remove(voo);
    }

    public Voo buscarVooPorNumero(String numeroVoo) {
        for (Voo voo : voosOperados) {
            if (voo.getNumeroVoo().equals(numeroVoo)) {
                return voo;
            }
        }

        return null;
    }

    public List<Voo> listarVoos() {
        return voosOperados;
    }
}
