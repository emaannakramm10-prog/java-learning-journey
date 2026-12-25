import java.util.Scanner;

public class MadLibs{

    // MAD LIBS GAME
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String noun1;
        String noun2;
        int age;
        String adj;
        String pronoun;
        String verb;
        String adj2;
        String disease;

        System.out.print("\nEnter your name:");
        noun1 = scanner.nextLine();
        System.out.print("\nEnter a nickname:");
        noun2 = scanner.nextLine();
        System.out.print("\nEnter a human race:");
        adj = scanner.nextLine();
        System.out.print("\nEnter a pronoun:");
        pronoun = scanner.nextLine();
        System.out.print("\nWhat age you felt most happy, enter that age:");
        age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("\nEnter a disease:");
        disease = scanner.nextLine();
        System.out.print("\nEnter a verb(action):");
        verb = scanner.nextLine();
        System.out.print("\nEnter a action end with -ing:");
        adj2 = scanner.nextLine();

        System.out.println("My name is " + noun1 + "😊 but i'm also known as " + noun2);
        System.out.print("👌.I am into " + adj + "😁 " + pronoun + "of age no more than " + age +
                "🚔 like they say better late than never╰(*°▽°*)╯,\nthis side of me makes me " + verb
                + "(^///^) and i love it.;). I am never going to " + adj + " \nas I have " + disease);

        scanner.close();

    }
}