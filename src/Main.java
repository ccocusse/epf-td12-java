import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Exercice2.executer();
            System.out.println();
            Exercice1.executer(scanner);
        }
    }
}