import java.util.List;

public interface OperacoesPassagem {
public void reservarPassagem(Passageiro passageiro, Voo voo, ClasseVoo classe);
public void cancelarPassagem(int id);
public void confirmarPassagem(int id);
public Passagem consultarPassagem(int id);
public List<Passagem> listarPassagensPorCpf(String cpf); 
    //interface
    // Métodos (apenas assinaturas)
/*reservarPassagem(Passageiro, Voo, ClasseVoo), 
cancelarPassagem(int id), 
confirmarPassagem(int id),
consultarPassagem(int id),
listarPassagensPorCpf(String cpf)*/
}
