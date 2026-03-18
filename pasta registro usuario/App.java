import java.util.Scanner;

public class App{
    public static void main (String[]args){
        Scanner entrada = new Scanner (System.in);
        UserRepository repository = new UserRepository();

        int opcao = -1;
        int id = 1;

        while(opcao != 0){
            System.out.println("SELECIONE O SEU JOGO FAVORITO:");
            System.out.println("1- DARK SOULS");
            System.out.println("2- ELDEN RING");
            System.out.println("3- DETROIT: BECOME HUMAN");
            System.out.println("4- CS:GO");
            System.out.println("5- LIST OF USERS");
            System.out.println("0- BACK");
            System.out.println("CHOICE:");
            opcao = entrada.nextInt();
            entrada.nextLine();

            if (opcao >= 1 && opcao <= 4){
                System.out.println("Qual o seu nome?: ");
                String nameUser = entrada.nextLine();
                String nameGame = "";

                if(opcao == 1)
                    nameGame = "DARK SOULS";
                else if (opcao == 2)
                    nameGame = "ELDEN RING";
                else if (opcao == 3)
                    nameGame = "DETROIT: BECOME HUMAN";
                else if (opcao ==4)
                    nameGame = "CS:GO";

                User user = new User (id++, nameUser, nameGame);
                repository.salvar(user);

                System.out.println("Registered Data!");
            }
            else if (opcao == 5){
                System.out.println("------LISTA DE CADASTRADOS------");
                for (User username : repository.listarTudo())
                System.out.println("id : " +  username.getId() + " I " + "NAME:  " + username.getNameUser() + " I " + "GAME: " + username.getNameGame());
            }
            System.out.println("Até logo amigo!!");
        }
    }
}