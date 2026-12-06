package edu.byu.cs.sonar;

import java.io.FileNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomFileReaderTest {

    private CustomFileReader sut;

    @BeforeEach
    void setUp() {
        sut = new CustomFileReader("readMe1.txt");
    }

    @Test
    void testHowManyWordsInFile() throws FileNotFoundException {
        assertEquals(4, sut.howManyWordsInFile(), "There should be 4 words in readMe1.txt");
    }

    @Test
    void testReturnThatWord() throws FileNotFoundException {
        assertEquals("I", sut.returnThatWord(1), "The first word should be I in readMe1.txt");
    }

    @Test
    void testFindNewWord() throws FileNotFoundException {
        sut.findNewWord("C");
        assertEquals("Computer ", sut.getNewSentence(), "Computer should be found when C queried");
    }

    @Test
    void testGetNewSentence() {
        assertEquals("", sut.getNewSentence(), "New sentence should be empty initially");
    }

    @Test
    void setNewSentence() {
        String betterSentence = "New Sentence.";
        sut.setNewSentence(betterSentence);
        assertEquals(betterSentence, sut.getNewSentence());
    }

    @Test
    void testRejectsPathTraversal() {
        assertThrows(IllegalArgumentException.class, () -> new CustomFileReader("../readMe1.txt"),
                "Paths outside the working directory should be rejected");
    }

    @Test
    void testEqualsSameState() {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        assertEquals(sut, other, "Readers on the same file with the same state should be equal");
        assertEquals(sut.hashCode(), other.hashCode(), "Equal readers must have equal hash codes");
    }

    @Test
    void testEqualsSameInstance() {
        assertEquals(sut, sut, "A reader should equal itself");
    }

    @Test
    void testNotEqualToNullOrOtherType() {
        assertNotEquals(null, sut, "A reader should not equal null");
        assertNotEquals("readMe1.txt", sut, "A reader should not equal a String");
    }

    @Test
    void testNotEqualDifferentPath() {
        assertNotEquals(sut, new CustomFileReader("readMe2.txt"), "Different files should not be equal");
    }

    @Test
    void testNotEqualDifferentSentence() {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        other.setNewSentence("Different");
        assertNotEquals(sut, other, "Different sentences should not be equal");
    }

    @Test
    void testNotEqualDifferentCount() throws FileNotFoundException {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        other.howManyWordsInFile();
        assertNotEquals(sut, other, "Different word counts should not be equal");
    }

    @Test
    void testToString() throws FileNotFoundException {
        sut.setNewSentence("Hello");
        sut.howManyWordsInFile();
        assertEquals("Hello 4", sut.toString(), "toString should be sentence then count");
    }
}
