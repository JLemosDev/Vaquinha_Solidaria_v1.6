import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean executando = true;
            
            while (executando) {
                System.out.println("\n========== SISTEMA DE VAQUINHA ==========");
                System.out.println("1. Gerenciar Vaquinhas");
                System.out.println("2. Gerenciar Doadores");
                System.out.println("3. Gerenciar Organizadores");
                System.out.println("4. Registrar Doação");
                System.out.println("5. Processar Pagamento");
                System.out.println("6. Gerar Relatório");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opção: ");
                
                try {
                    int opcao = scanner.nextInt();
                    scanner.nextLine();
                    
                    switch (opcao) {
                        case 1 -> executarVaquinha();
                        case 2 -> executarDoador();
                        case 3 -> executarOrganizador();
                        case 4 -> executarDoacao();
                        case 5 -> executarPagamento();
                        case 6 -> executarRelatorio();
                        case 0 -> {
                            executando = false;
                            System.out.println("\nAplicação encerrada!");
                        }
                        default -> System.out.println("Opção inválida!");
                    }
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                    scanner.nextLine();
                }
            }
        }
    }

    private static void executarVaquinha() throws Exception {
        System.out.println("\nExecutando módulo de Vaquinhas...");
        ui.MainVaquinha.main(new String[]{});
    }

    private static void executarDoador() throws Exception {
        System.out.println("\nExecutando módulo de Doadores...");
        ui.MainDoador.main(new String[]{});
    }

    private static void executarOrganizador() throws Exception {
        System.out.println("\nExecutando módulo de Organizadores...");
        ui.MainOrganizador.main(new String[]{});
    }

    private static void executarDoacao() throws Exception {
        System.out.println("\nExecutando módulo de Doações...");
        ui.MainDoacao.main(new String[]{});
    }

    private static void executarPagamento() throws Exception {
        System.out.println("\nExecutando módulo de Pagamentos...");
        ui.MainPagamento.main(new String[]{});
    }

    private static void executarRelatorio() throws Exception {
        System.out.println("\nExecutando módulo de Relatórios...");
        ui.MainRelatorio.main(new String[]{});
    }
}
