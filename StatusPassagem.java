

public enum StatusPassagem {
    // Valores
RESERVADA,CONFIRMADA, CANCELADA;
// Métodos
//values(), valueOf(), name(), ordinal()
public void exibirStatus() {
    switch (this) {
        case RESERVADA:
            System.out.println("A passagem está reservada.");
            break;
        case CONFIRMADA:
            System.out.println("A passagem está confirmada.");
            break;
        case CANCELADA:
            System.out.println("A passagem foi cancelada.");
            break;
    }
}

}