import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class GCContent {

    public static void main(String[] args) throws IOException {
        String path1, path2;
        StringBuilder exons, introns;
        ArrayList<Double> exonGC;
        ArrayList<Double> intronGC;


        path1 = "/users/nathanielrocha/downloads/intro to software dev/Human_TP53_Exons.fasta";
        path2 = "/users/nathanielrocha/downloads/intro to software dev/Human_TP53_Introns.fasta";

        exons = fileParser(path1);
        introns = fileParser(path2);

        exonGC = GC(exons);
        intronGC = GC(introns);

        writeFile(exonGC, intronGC);
    }


    public static void writeFile(ArrayList<Double> exonGC, ArrayList<Double> intronGC) {
        try (FileWriter writer = new FileWriter("gc_data.csv")) {
            writer.write("Index,ExonGC%,IntronGC%\n");

            for (int i = 0; i < intronGC.size(); i++) {

                int windowIndex = i * 50;

                writer.write(windowIndex + "," +
                        String.format("%.2f", exonGC.get(i)) + "," +
                        String.format("%.2f", intronGC.get(i)) + "\n");
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

        public static ArrayList<Double> GC (StringBuilder DNA){
            ArrayList<Double> gcValues = new ArrayList<>();

            for (int i = 0; i <= DNA.length() - 50; i += 50) {
                int gCount = 0;
                int cCount = 0;

                String window = DNA.substring(i, i + 50);

                for (char c : window.toCharArray()) {
                    if (c == 'G') {
                        gCount++;
                    } else if (c == 'C') {
                        cCount++;
                    }
                }

                double GC = ((double) (gCount + cCount) / 50) * 100;

                gcValues.add(GC);

            }
            return gcValues;
        }

        public static StringBuilder fileParser (String path) throws FileNotFoundException {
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
