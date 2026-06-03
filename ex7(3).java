import java.util.Scanner;

public class CharacterCount {
    static int countCharacters(String sentence) {
        return sentence.replace(" ", "").length();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Sentence: ");
        String sentence = sc.nextLine();

        System.out.println("Character Count: " + countCharacters(sentence));
    }
}