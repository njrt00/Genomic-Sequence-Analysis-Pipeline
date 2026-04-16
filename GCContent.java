import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class GCContent {

    public static void main(String[] args) throws IOException {
        // File paths for exon and intron FASTA files
        String path1, path2;

        // DNA sequences stored as continuous strings
        StringBuilder exons, introns;

        // Lists to store GC percentage values for each window
        ArrayList<Double> exonGC;
        ArrayList<Double> intronGC;

        // Hardcoded file paths
        path1 = "/users/nathanielrocha/downloads/intro to software dev/Human_TP53_Exons.fasta";
        path2 = "/users/nathanielrocha/downloads/intro to software dev/Human_TP53_Introns.fasta";

        // Parse FASTA files into single continuous DNA strings
        exons = fileParser(path1);
        introns = fileParser(path2);

        // Compute GC content using sliding window of size 50
        exonGC = GC(exons);
        intronGC = GC(introns);

        // Write results to CSV file
        writeFile(exonGC, intronGC);
    }


    public static void writeFile(ArrayList<Double> exonGC, ArrayList<Double> intronGC) {
        // Writes GC content results to a CSV file
        try (FileWriter writer = new FileWriter("gc_data.csv")) {

            // CSV header row
            writer.write("Index,ExonGC%,IntronGC%\n");

            // Loop through GC values and write to file
            for (int i = 0; i < intronGC.size(); i++) {

                // Convert window index back to DNA position
                int windowIndex = i * 50;

                // Write exon and intron GC values with formatting
                writer.write(windowIndex + "," +
                        String.format("%.2f", exonGC.get(i)) + "," +
                        String.format("%.2f", intronGC.get(i)) + "\n");
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    public static ArrayList<Double> GC(StringBuilder DNA) {
        // Calculates GC content using a sliding window of size 50
        ArrayList<Double> gcValues = new ArrayList<>();

        // Move through DNA in steps of 50 bases
        for (int i = 0; i <= DNA.length() - 50; i += 50) {

            int gCount = 0;
            int cCount = 0;

            // Extract 50-base window
            String window = DNA.substring(i, i + 50);

            // Count G and C bases in the window
            for (char c : window.toCharArray()) {
                if (c == 'G') {
                    gCount++;
                } else if (c == 'C') {
                    cCount++;
                }
            }

            // Compute GC percentage
            double GC = ((double) (gCount + cCount) / 50) * 100;

            gcValues.add(GC);
        }

        return gcValues;
    }

    public static StringBuilder fileParser(String path) throws FileNotFoundException {
        // Reads FASTA file and builds a continuous DNA sequence string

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

            // Append DNA sequence (remove whitespace)
            DNA.append(line.trim());
        }

        sc.close();

        return DNA;
    }
}
