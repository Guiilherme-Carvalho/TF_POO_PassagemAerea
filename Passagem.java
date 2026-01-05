public class Passagem {
    // Atributos
private int id;
private Passageiro passageiro;
private Voo voo;
private ClasseVoo classe;
private double valor;
private StatusPassagem status;

public Passagem(int id, Passageiro passageiro, Voo voo, ClasseVoo classe, double valor, StatusPassagem status) {
    this.id = id;
    this.passageiro = passageiro;
    this.voo = voo;
    this.classe = classe;
    this.valor = valor;
    this.status = status;
}

public int getId() {
    return id;
}
public void setId(int id) {
    this.id = id;
}
public Passageiro getPassageiro() {
    return passageiro;
}
public void setPassageiro(Passageiro passageiro) {
    this.passageiro = passageiro;
}
public Voo getVoo() {
    return voo;
}
public void setVoo(Voo voo) {
    this.voo = voo;
}
public ClasseVoo getClasse() {     
    return classe;
}
public void setClasse(ClasseVoo classe) {
    this.classe = classe;
}
public double getValor() {
    return valor;
}
public void setValor(double valor) {
    this.valor = valor;
}
public StatusPassagem getStatus() {
    return status;
}
public void setStatus(StatusPassagem status) {
    this.status = status;
}
public boolean isConfirmada() {
    if (this.status == StatusPassagem.CONFIRMADA) {
        return true;
    }
    return false;
}
public boolean isCancelada() {
    if (this.status == StatusPassagem.CANCELADA) {
        return true;
    }
    return false;
}

// Métodos
/*getId(), setId(), getPassageiro(), setPassageiro(), getVoo(), setVoo(), 
getClasse(), setClasse(), getValor(), setValor(), getStatus(), setStatus(),
isConfirmada(), isCancelada()*/
}
