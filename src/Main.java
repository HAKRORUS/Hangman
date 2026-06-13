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
        Scanner sc = new Scanner(System.in);
        String[] rusAlphabet = new String[] {"а","б","в","г","д","е","ё","ж","з","и","й","к","л","м","н","о","п","р","с","т","у","ф","х","ц","ч","ш","щ","ъ","ы","ь","э","ю","я"};
        ArrayList<String> enteredLetters = new ArrayList<>();
        String word;
        String[] hiddenWord;
        String currentLetter;
        int fails;
        boolean isWin = false;

        while (!isExit) {
            fails = 0;
            enteredLetters.clear();
            System.out.println("[N]ew game or [E]xit?");
            exitString = sc.nextLine();

            if (exitString.equalsIgnoreCase("e")) {
                System.out.println("Exit");
                isExit = true;

            } if (exitString.equalsIgnoreCase("n")) {

                System.out.println("New game");
                word = randomWordMethod(randomWordList);
                hiddenWord = new String[word.length()];
                Arrays.fill(hiddenWord, "*");

                while (fails < 7) {
                    if (enteredLetters.isEmpty()) {
                        System.out.println("\n\nзагаданное слово: " + Arrays.toString(hiddenWord) + " Введите любую букву, у вас осталось " + (7 - fails) + " попытка(ки).\n");
                    } else {
                        System.out.println("\n\nзагаданное слово: " + Arrays.toString(hiddenWord) + " Введите любую букву, у вас осталось " + (7 - fails) + " попытка(ки).\n" +
                                "введенные буквы: " + enteredLetters);
                    }
                    currentLetter = sc.nextLine();
                    if (!(enteredLetters.contains(currentLetter))) {
                        if (Arrays.asList(Arrays.stream(rusAlphabet).toArray()).contains(currentLetter)) {
                            enteredLetters.add(currentLetter);
                            if (word.contains(currentLetter)) {
                                for (int i = 0; i < word.length(); i++) {
                                    if (currentLetter.equals(String.valueOf(word.charAt(i)))) {
                                        System.out.println("\n\nВы угадали.");
                                        hiddenWord[i] = currentLetter;
                                        if (String.join("", hiddenWord).equals(word)) {
                                            isWin = true;
                                            fails = 666;
                                        }
                                    }
                                }
                            } else {
                                failPrint(fails);
                                fails+=1;
                            }

                        } else System.out.println("Введите одну букву русского алфавита. \n\n");
                    } else System.out.println("Такая буква уже была \n\n");
                }
                if (isWin) {
                    System.out.println("Поздравляю вы выйграли слово было " + word);
                } else {
                    System.out.println("Вы проиграли слово было " + word);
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
        return word.get((int) (Math.random() * word.size()));

    }
    public static void failPrint(int fail) {

        System.out.println("\n\nВы не угадали.");

        switch (fail) {
            case 0:
                System.out.println(
                        "  +---+\n" +
                        "  |   |\n" +
                        "      |\n" +
                        "      |\n" +
                        "      |\n" +
                        "      |\n" +
                        "========= \n\n");
                break;
            case 1:
                System.out.println(
                        "  +---+\n" +
                        "  |   |\n" +
                        "  o   |\n" +
                        "      |\n" +
                        "      |\n" +
                        "      |\n" +
                        "========= \n\n");
                break;

            case 2:
                System.out.println(
                        "  +---+\n" +
                        "  |   |\n" +
                        "  o   |\n" +
                        "  |   |\n" +
                        "      |\n" +
                        "      |\n" +
                        "========= \n\n");

            break;
            case 3:
                System.out.println(
                        "  +---+\n" +
                        "  |   |\n" +
                        "  o   |\n" +
                        " /|   |\n" +
                        "      |\n" +
                        "      |\n" +
                        "========= \n\n");
                break;
            case 4:
                System.out.println(
                        "  +---+\n" +
                        "  |   |\n" +
                        "  o   |\n" +
                        " /|\\  |\n" +
                        "      |\n" +
                        "      |\n" +
                        "========= \n\n");
                break;
            case 5:
                System.out.println(
                        "  +---+\n" +
                        "  |   |\n" +
                        "  o   |\n" +
                        " /|\\  |\n" +
                        " /    |\n" +
                        "      |\n" +
                        "========= \n\n");
                break;
            case 6:
                System.out.println(
                        "  +---+\n" +
                        "  |   |\n" +
                        "  o   |\n" +
                        " /|\\  |\n" +
                        " / \\  |\n" +
                        "      |\n" +
                        "========= \n\n");
                break;
        }
    }
}
