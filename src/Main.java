import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static List<String> randomWordList = new ArrayList<>();

    public static void main(String[] args) {
        boolean isExit = false;
        String exitString;
        Scanner exitScanner = new Scanner(System.in);
        Scanner letterScanner = new Scanner(System.in);
        String[] rusAlphabet = new String[] {"а","б","в","г","д","е","ё","ж","з","и","й","к","л","м","н","о","п","р","с","т","у","ф","х","ц","ч","ш","щ","ъ","ы","ь","э","ю","я"};
        String word;
        String hiddenWord = "";
        int fails = 0;

        while (!isExit) {

            System.out.println("[N]ew game or [E]xit?");
            exitString = exitScanner.nextLine();

            if (exitString.equalsIgnoreCase("e")) {
                System.out.println("Exit");
                isExit = true;

            } if (exitString.equalsIgnoreCase("n")) {

                System.out.println("New game");
                word = randomWordMethod(randomWordList);
                for (int i = 0; i < word.length(); i++) hiddenWord+=("*");
                System.out.println("загаданное слово: " + hiddenWord + " Введите любую букву.");

                while (fails <= 7) {

                }
            }
        }

    }
    public static String randomWordMethod(List<String> word) {
        try (BufferedReader br = new BufferedReader(new FileReader("words"))) {
            String line;
            while((line = br.readLine()) != null) {
                word.add(line);
            }
        }
        catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
        return word.get((int) (Math.random() * word.size())+1);

    }
}