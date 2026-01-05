import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextField;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PainelCadastro {
    private JPanel panel;
    private JTextField campoNome;
    private JTextField campoCpf;
    private JComboBox<Voo> comboVoos;
    private JComboBox<ClasseVoo> comboClasse;
    private JButton botaoSalvar;
    private JButton botaoIrConsulta;

    public PainelCadastro(PassagemService passagemService, InterfacePassagem mainFrame) {
        panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 250, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Compra de Passagens Aéreas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; panel.add(titulo, gbc);
        gbc.gridwidth = 1;

        campoNome = new JTextField(20);
        campoCpf = new JTextField(15);
        comboVoos = new JComboBox<>();
        // Popular comboVoos com os voos disponíveis
        for (Voo voo : passagemService.sistema.listarVoos()) {
            comboVoos.addItem(voo);
        }
        comboVoos.setRenderer(new javax.swing.ListCellRenderer<Voo>() {
            @Override
            public java.awt.Component getListCellRendererComponent(javax.swing.JList<? extends Voo> list, Voo value, int index, boolean isSelected, boolean cellHasFocus) {
                String texto = "";
                if (value != null) {
                    try {
                        texto = value.getNumeroVoo() + " - " + value.getOrigem() + " → " + value.getDestino() + " (" + value.getDataHora().toLocalDate() + ")";
                    } catch (Exception ex) {
                        texto = value.getNumeroVoo();
                    }
                }
                JLabel label = new JLabel(texto);
                if (isSelected) {
                    label.setBackground(list.getSelectionBackground());
                    label.setForeground(list.getSelectionForeground());
                    label.setOpaque(true);
                }
                return label;
            }
        });
        comboClasse = new JComboBox<>(ClasseVoo.values());
        botaoSalvar = new JButton("Salvar Passagem");
        botaoIrConsulta = new JButton("Consultar Passagens");

        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1; panel.add(campoNome, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("CPF:"), gbc);
        gbc.gridx = 1; panel.add(campoCpf, gbc);
        gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("Voo:"), gbc);
        gbc.gridx = 1; panel.add(comboVoos, gbc);
        gbc.gridx = 0; gbc.gridy = 4; panel.add(new JLabel("Classe:"), gbc);
        gbc.gridx = 1; panel.add(comboClasse, gbc);
        gbc.gridx = 0; gbc.gridy = 5; panel.add(botaoSalvar, gbc);
        gbc.gridx = 1; panel.add(botaoIrConsulta, gbc);

        botaoSalvar.setBackground(new Color(0, 123, 255));
        botaoSalvar.setForeground(Color.WHITE);
        botaoSalvar.setFocusPainted(false);
        botaoSalvar.setFont(new Font("Segoe UI", Font.BOLD, 14));

        botaoIrConsulta.setBackground(new Color(40, 167, 69));
        botaoIrConsulta.setForeground(Color.WHITE);
        botaoIrConsulta.setFocusPainted(false);
        botaoIrConsulta.setFont(new Font("Segoe UI", Font.BOLD, 14));

        botaoSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = campoNome.getText();
                String cpf = campoCpf.getText();
                Voo voo = (Voo) comboVoos.getSelectedItem();
                ClasseVoo classe = (ClasseVoo) comboClasse.getSelectedItem();
                if (nome.isEmpty() || cpf.isEmpty() || voo == null || classe == null) {
                    JOptionPane.showMessageDialog(panel, "Preencha todos os campos.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!cpf.matches("\\d{11}")) {
                    JOptionPane.showMessageDialog(panel, "CPF deve conter 11 dígitos.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                // Verifica duplicidade
                boolean existe = false;
                for (Passagem p : passagemService.sistema.listarPassagens()) {
                    if (p.getPassageiro() != null && p.getPassageiro().getCpf().equals(cpf) &&
                        p.getVoo() != null && p.getVoo().getNumeroVoo().equals(voo.getNumeroVoo()) &&
                        p.getClasse() == classe && p.getStatus() == StatusPassagem.RESERVADA) {
                        existe = true;
                        break;
                    }
                }
                if (existe) {
                    JOptionPane.showMessageDialog(panel, "Já existe uma passagem reservada para este passageiro, voo e classe.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Passageiro passageiro = new Passageiro();
                passageiro.setNome(nome);
                passageiro.setCpf(cpf);
                // Usa PassagemService para reservar corretamente
                passagemService.reservarPassagem(passageiro, voo, classe);
                // Salvar no CSV
                passagemService.arquivos.salvarPassagens("src/PassagensSalavas.csv", passagemService.sistema.getPassagens());
                JOptionPane.showMessageDialog(panel, "Passagem salva com sucesso!");
            }
        });

        botaoIrConsulta.addActionListener(e -> mainFrame.mostrarConsulta());
    }

    public JPanel getPanel() {
        return panel;
    }
}
