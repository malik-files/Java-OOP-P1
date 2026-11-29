import java.util.ArrayList;

/**
 *This class contains all the necessary methods to centre a paragraph of text: centre alignment.
 *
 * @author 220034617
 */
public class Centre {
    /**
     * centreAlignment method takes in paragraph(s) of text and centres the text based on the line length provided using '\s'
     * and '\n'. This method then returns the StringBuilder used to save the formatted text as a string.
     *
     * @param paragraphs a string array of paragraphs
     * @param lineLength the length every line in the paragraph should be after formatting
     * @return The formatted paragraphs as a String
     */
    public static String centreAlignment(String[] paragraphs, int lineLength) {

    int lineCounter = lineLength;
    StringBuilder text = new StringBuilder();
    StringBuilder finalText = new StringBuilder();

    for (int i = 0; i < paragraphs.length; i++) {

        String[] bagOfWords = paragraphs[i].split("[\s]");
        StringBuilder tentativeSentence = new StringBuilder();
        ArrayList<StringBuilder> bagOfSentences = new ArrayList<StringBuilder>();
        for (String word: bagOfWords) {

            if (((lineCounter - word.length()) >= 0) & (word != bagOfWords[bagOfWords.length - 1])) {

                tentativeSentence.append(word);
                lineCounter -= (word.length());
                if (lineCounter > 0) {
                    tentativeSentence.append('\s');
                    lineCounter -= 1;
                }
            } // there was a bug in an earlier iteration where the last word wasn't being added
            //    and formatted correctly so the last word was separated
            else if (word == bagOfWords[bagOfWords.length - 1]) {
                if ((lineCounter - word.length()) > 0) {

                tentativeSentence.append(word);
                }
                else {

                    bagOfSentences.add(tentativeSentence);
                    tentativeSentence = new StringBuilder();
                    tentativeSentence.append(word + '\s');

                }
                bagOfSentences.add(tentativeSentence);
            }
            else if (lineCounter == lineLength) {
                    tentativeSentence = new StringBuilder();
                    tentativeSentence.append(word);
                    bagOfSentences.add(tentativeSentence);
            }
            else {
                    bagOfSentences.add(tentativeSentence);
                    tentativeSentence = new StringBuilder();
                    tentativeSentence.append(word + '\s');
                    lineCounter = lineLength - word.length() - 1;

            }
        }
        for (StringBuilder sentence: bagOfSentences) { // this is build the paragraphs with the right amount of spacing using the predefined line length

            double repeat = ((double) lineLength - (double) sentence.toString().trim().length()) / 2; // the type casting solves a integer division issue
            int repeatAmount = (int) Math.round(repeat); //round the number and converts it spaces can be repeated
            if (repeatAmount < 0) {

                repeatAmount = 0;

            }

            if (sentence != bagOfSentences.get(bagOfSentences.size() - 1)) {
                // the same amount of space is added to the left and right to produce a centering effect. Additionally the strings are trimmed to proactively avoid any issue trailing whitespacing
                text.append("\s".repeat(repeatAmount) + sentence.toString().trim() + "\s".repeat(repeatAmount) + '\n');
            }
            else {
                text.append("\s".repeat(repeatAmount) + sentence.toString().trim() + "\s".repeat(repeatAmount)); //this is for the final sentence of the bag of sentences
            }
        }
        //joins all the paragraphs together to produce the final result
        finalText.append(text.toString());
        if (i < (paragraphs.length - 1)) {

            finalText.append('\n');

        }

        text = new StringBuilder();
        lineCounter = lineLength;
    }
    return (finalText.toString());
    }
}
