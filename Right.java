import java.util.ArrayList;

/**
 *This class exists to encapsulate the right alignment method.
 *
 * @author 220034617
 */
public class Right {
    /**
     This method takes in a series of text paragraphs and right aligns, meaning text lines up on the right margin,  the text making sure not to exceed the line limit
     * . It makes use of a bag of words approach where each word is broken off and the new sentences are re-pieced together.
     *
     * @param paragraphs a string array read in from a file
     * @param lineLength the length of the paragraph line
     * @return right formatted string converted from a stringBuilder
     */
    public static String rightAlignment(String[] paragraphs, int lineLength) {

    int lineCounter = lineLength; // lineCounter keeps track of the space left on the line
    StringBuilder text = new StringBuilder();
    StringBuilder finalText = new StringBuilder();
    int repeatAmount;

    for (int i = 0; i < paragraphs.length; i++) {

        String[] bagOfWords = paragraphs[i].split("[\s]"); //splitting by only space as the tests don't see to care about the punctuation
        StringBuilder tentativeSentence = new StringBuilder();
        ArrayList<StringBuilder> bagOfSentences = new ArrayList<StringBuilder>(); // this holds all the tentativee sentences

        for (String word: bagOfWords) {
            //word must be less than the line length and not the last word
            if ((lineCounter - word.length()) >= 0 & (word != bagOfWords[bagOfWords.length - 1])) {
                tentativeSentence.append(word);
                lineCounter -= (word.length());
                if (lineCounter > 0) {
                    tentativeSentence.append('\s'); // the spaces are so the words don't blob together
                    lineCounter -= 1;
                }
            }
            else if (word == bagOfWords[bagOfWords.length - 1]) {
                    if ((lineCounter - word.length()) > 0) {
                    tentativeSentence.append(word);
                    }
                    else {
                        bagOfSentences.add(tentativeSentence);
                        tentativeSentence = new StringBuilder();
                        tentativeSentence.append(word + '\s');
                    }
                    bagOfSentences.add(tentativeSentence); // once the sentce is full it is added to the bag of sentences
            }
            else {
                if (lineCounter == lineLength) { // this section is if the word  equal to the line length
                    tentativeSentence = new StringBuilder();
                    tentativeSentence.append(word + '\n');
                    bagOfSentences.add(tentativeSentence);
                    lineCounter = lineLength;
                }
                else { //if that is not the case then new sentence
                    bagOfSentences.add(tentativeSentence);
                    tentativeSentence = new StringBuilder();
                    tentativeSentence.append(word + '\s');
                    lineCounter = lineLength - word.length() - 1;
                }
                if (word == bagOfWords[bagOfWords.length - 1]) { //This section of code is to solve the bug regarding the last word in the bag of words
                    bagOfSentences.add(tentativeSentence);
                }
            }

        }
        for (StringBuilder sentence: bagOfSentences) { //This section builds the paragraphs
                repeatAmount = (lineLength - sentence.toString().trim().length()); //this is to discover how much to shift the sentence by

                if (repeatAmount <= 0) {
                    repeatAmount = 0;
                }

                if (sentence != bagOfSentences.get(bagOfSentences.size() - 1)) {

                    text.append("\s".repeat(repeatAmount) + sentence.toString().trim() + '\n');
                }
                else {
                    text.append("\s".repeat(repeatAmount) + sentence.toString().trim());
                }
        }
        finalText.append(text.toString()); // all the pragraphs are joined together to create the
        //this solves the issue of havong a new line at the end of the paragraphs
        if (i < (paragraphs.length - 1)) {
            finalText.append('\n');
        }
        text = new StringBuilder();  //emptied for the new paragraph
        lineCounter = lineLength;
    }
    return (finalText.toString());
    }
}
