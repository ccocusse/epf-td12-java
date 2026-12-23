public class Exercice2 {

    public static void executer() {
        System.out.println("=== Exercice 2 : Règles de priorité ===");

        // 1. Déclaration / initialisation
        int a = 1, b = 2, c = 3, d;
        System.out.println("1. Init -> a=" + a + ", b=" + b + ", c=" + c);

        // 2. Parenthèses prioritaires
        a = 1; b = 2; c = 3;
        d = (a + b) * (2 - c);
        System.out.println("2. d=(a+b)*(2-c) -> d=" + d + " (a=" + a + ", b=" + b + ", c=" + c + ")");

        // 3. Multiplication avant addition/soustraction
        a = 1; b = 2; c = 3;
        d = a + b * 2 - c;
        System.out.println("3. d=a+b*2-c -> d=" + d + " (a=" + a + ", b=" + b + ", c=" + c + ")");

        // 4. Post-incréments
        a = 1; b = 2; c = 3;
        d = a++ + b + c++;
        System.out.println("4. d=a+++b+c++ -> d=" + d + " (a=" + a + ", b=" + b + ", c=" + c + ")");

        // 5. Pré-incrément + post-incrément
        a = 1; b = 2; c = 3;
        d = ++a + b + c++;
        System.out.println("5. d=++a+b+c++ -> d=" + d + " (a=" + a + ", b=" + b + ", c=" + c + ")");
    }
}