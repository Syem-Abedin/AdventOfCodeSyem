import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day1 {
    public static void main(String[] args) throws FileNotFoundException {
        System.out.println(readLock());
    }
    public static int readLock() throws FileNotFoundException {
        File f = new File("Combinations.txt");
        Scanner s = new Scanner(f);
        int count = 50;
        int zeros = 0;
        String current = "";
        while (s.hasNext()) {
            current = s.next();
            if (current.substring(0,1).equals("R")) {
                count += Integer.parseInt(current.substring(1));
            } else {
                count -= Integer.parseInt(current.substring(1));
            }
            if (count < 0) count = 99 + count;
            for (count; count < 0; count += 99) {

            }
            if (count > 99) count = count - 99;
            if (count == 0) zeros++;
        }
        return zeros;
    }
}
f