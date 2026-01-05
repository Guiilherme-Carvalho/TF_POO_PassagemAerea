import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PainelConsulta {
    private JPanel panel;
    private JTable tabelaPassagens;
    private JTextField campoBusca;
    private JButton botaoBuscar;
    private JButton botaoIrCadastro;
    private DefaultTableModel modeloTabela;

    public PainelConsulta(PassagemService passagemService, InterfacePassagem mainFrame) {
        panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 250, 255));
        JPanel topo = new JPanel();
        topo.setBackground(new Color(220, 230, 241));
        JLabel titulo = new JLabel("Consulta de Passagens");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        topo.add(titulo);
        campoBusca = new JTextField(15);
        botaoBuscar = new JButton("Buscar");
        botaoIrCadastro = new JButton("Novo Cadastro");
        topo.add(new JLabel("Buscar por CPF:"));
        topo.add(campoBusca);
        topo.add(botaoBuscar);
        topo.add(botaoIrCadastro);

        modeloTabela = new DefaultTableModel(new Object[]{"ID", "Nome", "CPF", "Voo", "Classe", "Status"}, 0);
        tabelaPassagens = new JTable(modeloTabela);
        tabelaPassagens.setRowHeight(28);
        tabelaPassagens.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabelaPassagens.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        JScrollPane scroll = new JScrollPane(tabelaPassagens);

        panel.add(topo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        botaoBuscar.setBackground(new Color(0, 123, 255));
        botaoBuscar.setForeground(Color.WHITE);
        botaoBuscar.setFocusPainted(false);
        botaoBuscar.setFont(new Font("Segoe UI", Font.BOLD, 14));

        botaoIrCadastro.setBackground(new Color(40, 167, 69));
        botaoIrCadastro.setForeground(Color.WHITE);
        botaoIrCadastro.setFocusPainted(false);
        botaoIrCadastro.setFont(new Font("Segoe UI", Font.BOLD, 14));

        botaoBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cpfBusca = campoBusca.getText();
                modeloTabela.setRowCount(0);
                java.util.List<Passagem> passagens;
                if (cpfBusca.isEmpty()) {
                    passagens = passagemService.sistema.listarPassagens();
                } else {
                    passagens = passagemService.listarPassagensPorCpf(cpfBusca);
                }
                for (Passagem p : passagens) {
                    Voo v = p.getVoo();
                    modeloTabela.addRow(new Object[]{
                        p.getId(),
                        p.getPassageiro() != null ? p.getPassageiro().getNome() : "",
                        p.getPassageiro() != null ? p.getPassageiro().getCpf() : "",
                        v != null ? v.getNumeroVoo() : "",
                        p.getClasse() != null ? p.getClasse().name() : "",
                        p.getStatus() != null ? p.getStatus().name() : ""
                    });
                }
            }
        });

        botaoIrCadastro.addActionListener(e -> mainFrame.mostrarCadastro());
    }

    public JPanel getPanel() {
        return panel;
    }
}
