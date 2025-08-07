import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Iphone meuIphone = new Iphone();
        Scanner scanner = new Scanner(System.in);
        var option = -1;
        while(option !=0){
            System.out.println("\n--- Menu do iPhone ---");
            System.out.println("1. Tocar Música");
            System.out.println("2. Pausar Música");
            System.out.println("3. Selecionar Música");
            System.out.println("4. Ligar");
            System.out.println("5. Atender");
            System.out.println("6. Iniciar Correio de Voz");
            System.out.println("7. Exibir Página");
            System.out.println("8. Adicionar Nova Aba");
            System.out.println("9. Atualizar Página");
            System.out.println("0. Desligar iPhone (Sair)");
            System.out.print("Escolha uma opção: ");

            try{
                option = scanner.nextInt();
                scanner.nextLine();

                switch (option){
                    case 1:
                        meuIphone.tocar();
                        break;
                    case 2:
                        meuIphone.pausar();
                        break;
                    case 3:
                        System.out.print("Digite o nome da música: ");
                        String musica = scanner.nextLine();
                        meuIphone.selecionarMusica(musica);
                        break;
                    case 4:
                        System.out.print("Digite o número para ligar: ");
                        String numero = scanner.nextLine();
                        meuIphone.ligar(numero);
                        break;
                    case 5:
                        meuIphone.atender();
                        break;
                    case 6:
                        meuIphone.iniciarCorreioDeVoz();
                        break;
                    case 7:
                        System.out.print("Digite a URL da página: ");
                        String url = scanner.nextLine();
                        meuIphone.exibirPagina(url);
                        break;
                    case 8:
                        meuIphone.adicionarNovaAba();
                        break;
                    case 9:
                        meuIphone.atualizarPagina();
                        break;
                    case 0:
                        System.out.println("Desligando iPhone. Adeus!");
                        break;
                    default:
                        System.out.println("Opção inválida. Por favor, tente novamente.");
                        break;
                }
            }catch (InputMismatchException e){
                System.out.println("Entrada inválida. Digite um número válido");
                scanner.nextLine();
                option = -1;
            }
        }
        scanner.close();
    }
    }