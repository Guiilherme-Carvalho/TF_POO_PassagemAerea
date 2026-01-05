public enum ClasseVoo {
    ECONOMICA(500),
    EXECUTIVA(1200),
    PRIMEIRA_CLASSE(2500);

    private final double valor;

    ClasseVoo(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public static ClasseVoo fromString(String classe) {
        switch (classe.toUpperCase()) {
            case "ECONOMICA":
                return ECONOMICA;
            case "EXECUTIVA":
                return EXECUTIVA;
            case "PRIMEIRA_CLASSE":
                return PRIMEIRA_CLASSE;
            default:
                throw new IllegalArgumentException("Classe de voo inválida: " + classe);
        }
    }
}
