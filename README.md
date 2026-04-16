# Programming Assignment 4 - Bioinformatics

Group Members:
Name: Nathaniel Rocha (rocha162)

------------------------------------------------------------

Contributions:
Completed individually

------------------------------------------------------------

Special Features:
- FASTA file parsing that removes headers and whitespace
- K-mer frequency analysis using HashMap (top and bottom 5 k-mers)
- GC content calculation using a sliding window of 50 bases
- Python visualization of GC content using Matplotlib
- Mutation detection for codon-level changes (extra credit)

------------------------------------------------------------

How to Compile and Run:

Compile all Java files:
javac *.java

Run Main (which contains kMer analysis):
java Main

Run GC content program:
java GCContent

Run mutation detection program:
java Mutation

Run Python visualization:
python GCPlot.ipynb

------------------------------------------------------------

Known Bugs or Defects:
- File paths are hardcoded in GCContent.java
- Assumes DNA sequences are properly formatted FASTA files
- GC comparison assumes similar sequence lengths
- Mutation detection assumes sequences are aligned in reading frame
