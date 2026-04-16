import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        String path1, path2;
        StringBuilder humanDNA, zebrafishDNA;
        HashMap<String, Integer> map1 = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();
        int k;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the path of file 1: ");
        path1 = sc.nextLine();

        System.out.print("Enter the path of file 2: ");
        path2 = sc.nextLine();

        if (!path1.toLowerCase().contains("human")) {
            String temp;

            temp = path1;
            path1 = path2;
            path2 = temp;
        }

        humanDNA = fileParser(path1);
        zebrafishDNA = fileParser(path2);

        System.out.println("\nHuman TP53 Exons DNA Sequence: ");
        System.out.println(humanDNA + "\n");

        System.out.println("Zebrafish TP53 Exons DNA Sequence: ");
        System.out.println(zebrafishDNA + "\n");

        System.out.print("Enter an integer for a K-Mer sequence: ");
        k = sc.nextInt();

        System.out.println("\nHuman K-Mer DNA Sequences: ");
        kMer(k, humanDNA, map1);

        System.out.println("\nZebrafish K-Mer DNA Sequences: ");
        kMer(k, zebrafishDNA, map2);

        sc.close();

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

    public static void kMer(int k, StringBuilder dna, HashMap<String, Integer> m) {
        String window;

        for (int i = 0; i <= dna.length() - k; i++) {
            window = dna.substring(i, i + k);

            if (m.containsKey(window)) {
                m.put(window, m.get(window) + 1);
            }
            else {
                m.put(window, 1);
            }
        }

        ArrayList<HashMap.Entry<String, Integer>> list = new ArrayList<>(m.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        int limit = Math.min(5, list.size());

        System.out.println("\nTop 5:");
        for (int i = 0; i < limit; i++) {
            System.out.println(list.get(i).getKey() + " : " + list.get(i).getValue());
        }

        System.out.println("\nLower 5:");
        for (int i = list.size() - limit; i < list.size(); i++) {
            System.out.println(list.get(i).getKey() + " : " + list.get(i).getValue());
        }
    }
}
