import java.util.*;


public class Recursividade {

    public static int recursao(int limite, int somatoria){

        if (limite == 0){
            return somatoria;
        }

        if (limite % 2 == 0){
            somatoria += limite;
        }

        return recursao(limite - 1, somatoria);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha o número limite");
        int limite = scanner.nextInt();

        int soma = recursao(limite, 0);

        System.out.println(soma);

        scanner.close();
        }
    }
