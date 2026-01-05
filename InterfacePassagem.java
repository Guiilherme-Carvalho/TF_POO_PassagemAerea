
import javax.swing.*;
import java.awt.*;

public class InterfacePassagem extends JFrame {
	private PainelCadastro painelCadastro;
	private PainelConsulta painelConsulta;
	private CardLayout cardLayout;
	private JPanel painelPrincipal;

	public InterfacePassagem(PassagemService passagemService) {
		setTitle("Sistema de Passagens Aéreas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(800, 600);
		setLocationRelativeTo(null);

		cardLayout = new CardLayout();
		painelPrincipal = new JPanel(cardLayout);

		painelCadastro = new PainelCadastro(passagemService, this);
		painelConsulta = new PainelConsulta(passagemService, this);

		painelPrincipal.add(painelCadastro.getPanel(), "cadastro");
		painelPrincipal.add(painelConsulta.getPanel(), "consulta");

		setContentPane(painelPrincipal);
		mostrarCadastro();
	}

	public void mostrarCadastro() {
		cardLayout.show(painelPrincipal, "cadastro");
	}

	public void mostrarConsulta() {
		cardLayout.show(painelPrincipal, "consulta");
	}
}

