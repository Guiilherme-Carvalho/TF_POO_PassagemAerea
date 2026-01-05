import java.time.LocalDateTime;

public class PassagemException extends Exception {
    // Atributos
    private String tipoErro;
    private LocalDateTime dataErro;

    public PassagemException(String mensagem) {
        super(mensagem);
        this.dataErro = LocalDateTime.now();
    }

    public PassagemException(String mensagem, Throwable causa) {
        super(mensagem, causa);
        this.dataErro = LocalDateTime.now();
    }

    public PassagemException(String mensagem, String tipoErro) {
        super(mensagem);
        this.tipoErro = tipoErro;
        this.dataErro = LocalDateTime.now();
    }

    public String getTipoErro() {
        return tipoErro;
    }

    public void setTipoErro(String tipoErro) {
        this.tipoErro = tipoErro;
    }

    public LocalDateTime getDataErro() {
        return dataErro;
    }

    public void setDataErro(LocalDateTime dataErro) {
        this.dataErro = dataErro;
    }
}
