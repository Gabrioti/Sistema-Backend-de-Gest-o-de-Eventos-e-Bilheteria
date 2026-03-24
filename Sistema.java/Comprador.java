//import java.util.Scanner;

public class Comprador {
    private String nome;
    private boolean estudante;

    /*public static void main(String[] args) {
        Evento evento = new Evento("Hamlet", "20/10/2023", 50);

        boolean estudanteLocal;
        int opcao;
        boolean loop = true;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Olá, este é o sistema de venda de ingressos para eventos!");

        while (loop) {
            
            System.out.println("O que gostaria de fazer?");
            System.out.println("1. Comprar ingresso");
            System.out.println("2. Ver Vagas Disponíveis");
            System.out.println("3. Sair");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a nova linha após nextInt()

            
            switch (opcao) {
                case 1:

                if(evento.registrarVenda()){
                    
                    System.out.println("Por favor, insira seu nome:");

                    String nome = scanner.nextLine();

                    System.out.println("Por favor, indique se você é estudante (Sim/Não):");
                    String resposta = scanner.nextLine();

                    if(resposta.equalsIgnoreCase("Sim")){
                        estudanteLocal = true;
                    } else {
                        estudanteLocal = false;
                    }
                    Comprador comprador = new Comprador(nome, estudanteLocal);
                    System.out.println("Bem-vindo, " + comprador.getNome());    
                    
                    Ingresso ingresso = new Ingresso(100.0f, evento, comprador);

                    ingresso.exibirDetalhes();
                    break;
                } else {
                    System.out.println("Não foi possível comprar o ingresso. Tente novamente mais tarde.");
                    break;
                }

                case 2:
                    System.out.println("Vagas disponíveis para o evento " + evento.getNomeEvento() + ": " + evento.getIngressosDisponiveis());
                    break;

                case 3:
                    System.out.println("Saindo do sistema...");
                    loop = false;
                    break;

                default:
                    System.out.println("Opção inválida. Por favor, escolha uma opção válida.");
                    break;
            }
        }
        scanner.close();
    }*/

        Comprador(String nome, boolean estudante){
            this.nome = nome;
            this.estudante = estudante;
        }

        public String getNome() {
            return nome;
        }
        public boolean isEstudante() {
            return estudante;
        }

     
}