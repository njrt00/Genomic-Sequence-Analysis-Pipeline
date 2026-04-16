import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Mutation {
    public static void main (String[] args) throws FileNotFoundException {

        // File paths for healthy and diseased HBB FASTA sequences
        String path1 = "/users/nathanielrocha/downloads/intro to software dev/Human_HGG_Exons_Healthy.fasta";
        String path2 = "/users/nathanielrocha/downloads/intro to software dev/Human_HGG_Exons_Diseased.fasta";

        // Parse FASTA files into continuous DNA strings
        StringBuilder healthy = fileParser(path1);
        StringBuilder diseased = fileParser(path2);

        // Compare sequences for mutations
        mutationCheck(healthy, diseased);
    }

    public static void mutationCheck (StringBuilder healthy, StringBuilder diseased) {

        // Compare codons (groups of 3 bases) between healthy and diseased DNA
        for (int i = 0; i <= healthy.length() - 3; i += 3) {

            // Extract codon from each sequence
            String window1 = healthy.substring(i, i + 3);
            String window2 = diseased.substring(i, i + 3);

            // Check if codons differ (mutation detected)
            if (!window1.equals(window2)) {

                // Print mutation location and codon change
                System.out.printf(
                        "Mutation found at Index %d. Healthy codon %s changed to Stop Codon %s.\n",
                        i, window1, window2
                );
            }
        }
    }

    public static StringBuilder fileParser(String path) throws FileNotFoundException {

        // Reads FASTA file and returns full DNA sequence as one string
        Scanner sc;
        File file;
        StringBuilder DNA = new StringBuilder();

        file = new File(path);
        sc = new Scanner(file);

        // Read file line by line
        while (sc.hasNextLine()) {
            String line = sc.nextLine();

            // Skip FASTA header and empty lines
            if (line.isEmpty()) continue;
            if (line.startsWith(">")) continue;

            // Append DNA sequence
            DNA.append(line.trim());
        }

        sc.close();

        return DNA;
    }
}
