import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Mutation {
    public static void main (String[] args) throws FileNotFoundException {

        String path1 = "/users/nathanielrocha/downloads/intro to software dev/Human_HGG_Exons_Healthy.fasta";
        String path2 = "/users/nathanielrocha/downloads/intro to software dev/Human_HGG_Exons_Diseased.fasta";

        StringBuilder healthy = fileParser(path1);
        StringBuilder diseased = fileParser(path2);

        mutationCheck(healthy, diseased);

    }

    public static void mutationCheck (StringBuilder healthy, StringBuilder diseased) {

        for (int i = 0; i <= healthy.length() - 3; i += 3) {
            String window1 = healthy.substring(i, i + 3);
            String window2 = diseased.substring(i, i + 3);

            if (!window1.equals(window2)) {
                System.out.printf("Mutation found at Index %d. Healthy codon %s changed to Stop Codon %s.\n", i, window1, window2);
            }

        }

    }

    public static StringBuilder fileParser(String path) throws FileNotFoundException {
        Scanner sc;
        File file;
        StringBuilder DNA = new StringBuilder();
        file = new File(path);
        sc = new Scanner(file);

        while (sc.hasNextLine()) {
            String line = sc.nextLine();

            if (line.isEmpty()) continue;
            if (line.startsWith(">")) continue;

            DNA.append(line.trim());
        }

        sc.close();

        return DNA;
    }
}
