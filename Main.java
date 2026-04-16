import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        // File paths for the two DNA FASTA files
        String path1, path2;

        // DNA sequences stored as continuous strings
        StringBuilder humanDNA, zebrafishDNA;

        // HashMaps to store k-mer frequencies for each species
        HashMap<String, Integer> map1 = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();

        // Value of k for k-mer analysis
        int k;

        // Scanner for user input
        Scanner sc = new Scanner(System.in);

        // Prompt user for file paths
        System.out.print("Enter the path of file 1: ");
        path1 = sc.nextLine();

        System.out.print("Enter the path of file 2: ");
        path2 = sc.nextLine();

        // Simple check to assign human DNA correctly based on filename
        if (!path1.toLowerCase().contains("human")) {
            String temp;
            temp = path1;
            path1 = path2;
            path2 = temp;
        }

        // Parse FASTA files into DNA strings
        humanDNA = fileParser(path1);
        zebrafishDNA = fileParser(path2);

        // Print human DNA sequence
        System.out.println("\nHuman TP53 Exons DNA Sequence: ");
        System.out.println(humanDNA + "\n");

        // Print zebrafish DNA sequence
        System.out.println("Zebrafish TP53 Exons DNA Sequence: ");
        System.out.println(zebrafishDNA + "\n");

        // Prompt user for k value
        System.out.print("Enter an integer for a K-Mer sequence: ");
        k = sc.nextInt();

        // Perform k-mer analysis for human DNA
        System.out.println("\nHuman K-Mer DNA Sequences: ");
        kMer(k, humanDNA, map1);

        // Perform k-mer analysis for zebrafish DNA
        System.out.println("\nZebrafish K-Mer DNA Sequences: ");
        kMer(k, zebrafishDNA, map2);

        sc.close();
    }

    public static StringBuilder fileParser(String path) throws FileNotFoundException {

        // Reads FASTA file and returns DNA as a single continuous string
        Scanner sc;
        File file;
        StringBuilder DNA = new StringBuilder();

        file = new File(path);
        sc = new Scanner(file);

        // Read file line by line
        while (sc.hasNextLine()) {
            String line = sc.nextLine();

            // Skip empty lines and FASTA header lines
            if (line.isEmpty()) continue;
            if (line.startsWith(">")) continue;

            // Append cleaned DNA sequence
            DNA.append(line.trim());
        }

        sc.close();
        return DNA;
    }

    public static void kMer(int k, StringBuilder dna, HashMap<String, Integer> m) {

        // Performs k-mer frequency counting using a sliding window
        String window;

        for (int i = 0; i <= dna.length() - k; i++) {

            window = dna.substring(i, i + k);

            // Update frequency count in HashMap
            if (m.containsKey(window)) {
                m.put(window, m.get(window) + 1);
            } else {
                m.put(window, 1);
            }
        }

        // Convert HashMap to list for sorting
        ArrayList<HashMap.Entry<String, Integer>> list = new ArrayList<>(m.entrySet());

        // Sort k-mers by frequency (descending order)
        list.sort((a, b) -> b.getValue() - a.getValue());

        int limit = Math.min(5, list.size());

        // Print top 5 most frequent k-mers
        System.out.println("\nTop 5:");
        for (int i = 0; i < limit; i++) {
            System.out.println(list.get(i).getKey() + " : " + list.get(i).getValue());
        }

        // Print bottom 5 least frequent k-mers
        System.out.println("\nLower 5:");
        for (int i = list.size() - limit; i < list.size(); i++) {
            System.out.println(list.get(i).getKey() + " : " + list.get(i).getValue());
        }
    }
}
