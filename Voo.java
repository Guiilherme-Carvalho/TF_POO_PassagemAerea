import java.time.*;

public class Voo {
private String numeroVoo;
private String origem;
private String destino;
private LocalDateTime dataHora;
private int assentosDisponiveis;
private double precoBase;

public Voo(String numeroVoo, String origem, String destino, LocalDateTime dataHora, int assentosDisponiveis, double precoBase) {
    this.numeroVoo = numeroVoo;
    this.origem = origem;
    this.destino = destino;
    this.dataHora = dataHora;
    this.assentosDisponiveis = assentosDisponiveis;
    this.precoBase = precoBase;
}

public String getNumeroVoo() {
    return numeroVoo;
}
public void setNumeroVoo(String numeroVoo) {
    this.numeroVoo = numeroVoo;
}
public String getOrigem() {
    return origem;
} 

public void setOrigem(String origem) {
    this.origem = origem;
}
public String getDestino() {
    return destino;
}
public void setDestino(String destino) {
    this.destino = destino;
} 
public LocalDateTime getDataHora() {
    return dataHora;
}
public void setDataHora(LocalDateTime dataHora) {
    this.dataHora = dataHora;
}
public int getAssentosDisponiveis() {
    return assentosDisponiveis;
}
public void setAssentosDisponiveis(int assentosDisponiveis) {
    this.assentosDisponiveis = assentosDisponiveis;
}
public double getPrecoBase() {
    return precoBase;
}
public void setPrecoBase(double precoBase) {
    this.precoBase = precoBase;
}
public void decrementarAssentos() {
  int quantdade = getAssentosDisponiveis();
  for (int i = 0; i < 1; i++) {
    quantdade -= 1;
  }
  setAssentosDisponiveis(quantdade);
}
public void incrementarAssentos() {
  int quantdade = getAssentosDisponiveis();
  for (int i = 0; i < 1; i++) {
    quantdade += 1;
  }
  setAssentosDisponiveis(quantdade);
}
    
// Métodos
/*getNumero(), setNumero(), getOrigem(), setOrigem(), getDestino(), setDestino(), 
getDataHora(), setDataHora(), getAssentosDisponiveis(), setAssentosDisponiveis(),
getPrecoBase(), setPrecoBase(), decrementarAssentos(), incrementarAssentos()*/
}