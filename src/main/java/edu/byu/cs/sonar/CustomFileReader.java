package edu.byu.cs.sonar;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Scanner;

/**
 * This is a class that will handle the file reading
 */
class CustomFileReader {
    /**
     * Files may only be read from inside this directory (the working directory)
     */
    private static final Path BASE_DIR = Path.of("").toAbsolutePath().normalize();

    /**
     * The path of the file this reader reads from
     */
    private final String path;

    /**
     * The sentence that will be constructed
     */
    private String newSentence;
    /**
     * The number of words read in by the scanner
     */
    private int count;

    /**
     * Constructor for our class
     *
     * @param fileName the file to be read in
     */
    CustomFileReader(final String fileName) {
        path = safePath(fileName).toString();
        newSentence = "";
        count = 0;
    }

    /**
     * Opens a new Scanner on this reader's file with an explicit encoding.
     * Callers are responsible for closing it (use try-with-resources).
     *
     * @return a Scanner positioned at the start of the file
     * @throws FileNotFoundException if the file does not exist
     */
    private Scanner openScanner() throws FileNotFoundException {
        return new Scanner(new FileInputStream(path), StandardCharsets.UTF_8);
    }

    /**
     * Resolves a file name against the working directory and rejects any
     * path that escapes it (e.g. "../secret.txt" or an absolute path elsewhere)
     *
     * @param fileName the requested file
     * @return the normalized path, guaranteed to be inside BASE_DIR
     * @throws IllegalArgumentException if the path is outside BASE_DIR
     */
    private static Path safePath(final String fileName) {
        final Path resolved = BASE_DIR.resolve(fileName).normalize();
        if (!resolved.startsWith(BASE_DIR)) {
            throw new IllegalArgumentException("File must be inside " + BASE_DIR);
        }
        return resolved;
    }

    /**
     * This will find how many words are in the text file provided
     *
     * @return how many words in the file
     */
    int howManyWordsInFile() throws FileNotFoundException {
        try (Scanner s = openScanner()) {
            count = 0;
            while (s.hasNext()) {
                s.next();
                count++;
            }
        }
        return count;
    }

    /**
     * This will return the word at the given index in the text file
     *
     * @param index which number word should be taken back
     * @return correct word
     */
    String returnThatWord(final int index) throws FileNotFoundException {
        String returnWord = "";
        try (Scanner s = openScanner()) {
            for (int i = 0; i < index; i++) {
                returnWord = s.next();
            }
        }
        return returnWord;
    }

    /**
     * This will search for a word that contains the same letter as the
     * one provided in the argument and return that word
     *
     * @param letter eventually will be the character we are looking for in the word
     */
    void findNewWord(final CharSequence letter) throws FileNotFoundException {
        try (Scanner s = openScanner()) {
            String word = s.next();

            while (!word.contains(letter)) {
                word = s.next();
            }

            newSentence = newSentence + word + " ";
        }
    }

    /**
     * This is a standard getter
     *
     * @return the sentence created by the reader
     */
    String getNewSentence() {
        return newSentence;
    }

    /**
     * This is standard setter
     *
     * @param betterSentence The new sentence for the reader
     */
    void setNewSentence(final String betterSentence) {
        newSentence = betterSentence;
    }

    private int getCount() {
        return count;
    }

    private String getPath() {
        return path;
    }

    @Override
    public int hashCode() {
        return Objects.hash(path, newSentence, count);
    }

    @Override
    public String toString() {
        return newSentence + " " + count;
    }
    
    @Override
    public boolean equals(final Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || object.getClass() != this.getClass()) {
            return false;
        }

        final CustomFileReader comparedReader = (CustomFileReader) object;

        if (!comparedReader.getNewSentence().equals(newSentence)) {
            return false;
        }

        if (comparedReader.getCount() != count) {
            return false;
        }

        return comparedReader.getPath().equals(path);
    }
}
