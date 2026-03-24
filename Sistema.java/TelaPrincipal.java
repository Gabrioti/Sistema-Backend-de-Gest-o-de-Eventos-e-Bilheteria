import javax.swing.*;

public class TelaPrincipal {

    public static void main(String[] args) {

        Evento evento = new Evento("Hamlet", "20/10/2023", 50);

        JFrame frame = new JFrame("Sistema de Gestão de Eventos e Bilheteria");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        frame.add(panel);

        JLabel label = new JLabel("Bem-vindo ao Sistema de Gestão de Eventos e Bilheteria!" + " Evento: " + evento.getNomeEvento() + " Data: " + evento.getDataEvento() + " Vagas Disponíveis: " + evento.getIngressosDisponiveis());
        panel.add(label);


        JButton button = new JButton("Clique aqui para comprar!");
        panel.add(button);
        button.addActionListener(e -> {
        // O código aqui dentro SÓ roda no exato momento do clique!
        if(evento.registrarVenda()){
            String nome = JOptionPane.showInputDialog(frame, "Por favor, insira seu nome:");
            int resposta = JOptionPane.showConfirmDialog(frame, "Você é estudante?", "Confirmação", JOptionPane.YES_NO_OPTION);
            boolean estudanteLocal = (resposta == JOptionPane.YES_OPTION);
            Comprador comprador = new Comprador(nome, estudanteLocal);
            Ingresso ingresso = new Ingresso(100.0f, evento, comprador);
            ingresso.exibirDetalhes();
        } else {
            JOptionPane.showMessageDialog(frame, "Não foi possível comprar o ingresso. Tente novamente mais tarde.");
            }
        }
        );




        frame.setVisible(true);
    }
}