public class App {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            try {
                for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                    if ("Nimbus".equals(info.getName())) {
                        javax.swing.UIManager.setLookAndFeel(info.getClassName());
                        break;
                    }
                }
            } catch (Exception e) {
                // Se Nimbus não estiver disponível, usa o padrão
            }
            SistemaPassagem sistema = new SistemaPassagem();
            GerenciadorArquivos arquivos = new GerenciadorArquivos("src/PassagensSalavas.csv", "src/Voos.csv", "passageiros.txt");
            // Carregar voos do CSV
            for (Voo voo : arquivos.carregarVoos("src/Voos.csv")) {
                sistema.adicionarVoo(voo);
            }
            // Carregar passagens do CSV
            for (Passagem passagem : arquivos.carregarPassagens("src/PassagensSalavas.csv")) {
                sistema.adicionarPassagem(passagem);
            }
            PassagemService passagemService = new PassagemService(sistema, arquivos);
            InterfacePassagem frame = new InterfacePassagem(passagemService);
            frame.setVisible(true);

            // Salvar voos ao fechar a aplicação
            frame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    arquivos.salvarVoos("src/Voos.csv", sistema.listarVoos());
                }
            });
        });
    }
}