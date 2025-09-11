import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class GameUtils {
   private static final Scanner scanner = new Scanner(System.in);

    public static int getInt(String text){
        while (true) {
            System.out.print(text);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            } else {
                System.out.println("Enter a number!");
                scanner.next();
            }
        }
    }

    public static String createCode(int length){
        StringBuilder code = new StringBuilder();
        List<Integer> digits = IntStream.range(0, 10).boxed().collect(Collectors.toList());
        Collections.shuffle(digits);
        for(int i = 0; i < length; i++) code.append(digits.get(i));
        return code.toString();
    }

    public static void createFile(String name){
        try{
            File file = new File(name);
            if(!file.exists()) file.createNewFile();
        }catch(IOException e){
            System.out.println("File error: " + e.getMessage());
        }
    }

    public static void readHistory(String file){
        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            boolean empty = true;
            while ((line = reader.readLine()) != null){
                empty = false;
                String[] parts = line.split(",");

                System.out.println("|Level: " + parts[0] + "\n|Limit: " + parts[1] + "\n|Attempts: " + parts[2] +
                        "\n|Win: " + parts[3] + "\n|Lose: " + parts[4]);
            }
            if (empty) System.out.println("No history yet.");
        } catch (IOException e){
            System.out.println("Error opening file " + e.getMessage());
        }
    }

    public static void writeHistory(String file, Difficulty level, int limit, int attempts, int win, int lose){
        try(FileWriter writer = new FileWriter(file, true)){
            writer.write(level + "," + limit + "," + attempts + "," + win + "," + lose + "\n");
        }catch(IOException e){
            System.out.println("Write error:  " + e.getMessage());
        }
    }

    public static void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
