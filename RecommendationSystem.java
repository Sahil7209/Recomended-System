import java.util.Scanner;

public class RecommendationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(" Movie Recommendation System ");

        System.out.println("\nSelect your favorite category:");
        System.out.println("1. Action");
        System.out.println("2. Comedy");
        System.out.println("3. Horror");
        System.out.println("4. Science Fiction");
        System.out.println("5. Romance");
         System.out.println("6. Thriller");


        System.out.print("\nEnter your choice (1-6): ");
        int choice = sc.nextInt();

        System.out.println("\nRecommended Movies:");

        switch (choice) {

            case 1:
                System.out.println("- Kill");
                System.out.println("- URI: The Surgical Strike");
                System.out.println("- Mission Impossible");
                break;

            case 2:
                System.out.println("- 3 Idiots");
                System.out.println("- Hera Pheri");
                System.out.println("- Bhool Bhulaiyaa");
                break;

            case 3:
                System.out.println("- The Conjuring");
                System.out.println("- Insidious");
                System.out.println("- Annabelle");
                break;

            case 4:
                System.out.println("- Interstellar");
                System.out.println("- Inception");
                System.out.println("- The Martian");
                break;

            case 5:
                System.out.println("- Titanic");
                System.out.println("- Veer Zara");
                System.out.println("- Jab We Met");
                break;
             case 6:
                System.out.println("- Shutter Island");
                System.out.println("- Gone Girl");
                System.out.println("- Money Heist");
            break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}