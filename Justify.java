/**
 * The Justify class exists to encapsulate the justify method.
 *
 * @author 220034617
 *
 */
public class Justify {

    private static int lineSpaceCounter;

    private static StringBuilder text;

    private static StringBuilder finalText;

    /**
     * This method takes in a series of text paragraphs and justifies them aligns, meaning they are both right and left aligned simultaneously.
     * A line limit is used so any text that is over the line limit is either broken to fit the line or pushed to the new line.
     * It makes use of a bag of words approach, just like the other methods, where each word is broken off and the new sentences are re-pieced together.
     *
     * @param paragraphs a string array read in from a file
     * @param lineLength the length of the paragraph line
     * @return Justified paragraph (or set of paragraphs) converted from a stringBuilder
     */
    public static String justifyAlignment(String[] paragraphs, int lineLength) {
        if (lineLength < 2){
            lineLength = 2;
        } 
        lineSpaceCounter = lineLength;
        text = new StringBuilder();
        finalText = new StringBuilder();

        for (int i = 0; i < paragraphs.length; i++) {
            String[] bagOfWords = paragraphs[i].split("[\s]"); //split based on the space

            for (int j = 0; j < bagOfWords.length; j++) {
                /*for if the word fits perfectly */
                bagOfWords[j] = bagOfWords[j].trim(); //trim the wrod to remove any whitespaces that may appear
                int wordLength = bagOfWords[j].length(); // this keeps track of how long your owrd is and how much of the word is left to add
                if (bagOfWords[j].length() <= lineSpaceCounter) {
                    text.append(bagOfWords[j]);
                    lineSpaceCounter -=  bagOfWords[j].length();
                    if (lineSpaceCounter >= 1) {
                        text.append('\s'); // add a space if there is space left on the land
                        lineSpaceCounter -= 1;
                    }
                    if (lineSpaceCounter == 0 & (j != bagOfWords.length - 1)) {
                        text.append('\n'); //force us to go to a new line and and reset.
                        lineSpaceCounter = lineLength;
                    }
                }
                else {

                    if (bagOfWords[j].length() > lineSpaceCounter) { // since there is no more space on the line start breaking the word apart.

                        wordLength = bagOfWords[j].length();
                        int startingIndex = 0; //starting index of the word
                        if (lineSpaceCounter == 1) {
                            //just make a new line if there's only one space
                            text.append('\n');
                            lineSpaceCounter = lineLength;

                        }

                        int endingIndex = startingIndex + (lineSpaceCounter - 1); // this is where to stop the word
                        if (endingIndex > wordLength | startingIndex == endingIndex) {
                            //This is to solve a bug that occcured due to the line space counter and just add the word
                            text.append(bagOfWords[j]);
                            wordLength = 0;
                            lineSpaceCounter -= bagOfWords[j].length();
                            if (lineSpaceCounter >= 1) {
                                text.append('\s');
                                lineSpaceCounter -= 1;
                            }
                        }
                        while (wordLength > 0) { // the loop to keep breaking the word
                            if (lineSpaceCounter == wordLength) {
                                endingIndex += 1; //this increases the ending index to end the bug with the hyphen appearing at the end of a whole word
                            }
                            text.append(bagOfWords[j].substring(startingIndex, endingIndex));
                            wordLength -= bagOfWords[j].substring(startingIndex, endingIndex).length(); //reduce the word length appropriately
                            if (wordLength > 0) {
                                text.append("-\n");
                            }
                            else {

                                text.append("\n"); //this is for if the end of the world has been reached
                                lineSpaceCounter = lineLength;
                                wordLength = 0;
                                break; //reset everything and then break of of the loop for thus specific word

                            }
                            lineSpaceCounter = lineLength;
                            startingIndex = endingIndex;
                            if (wordLength < lineSpaceCounter) {
                                //adds the rest of the word if it fits on this new line
                                text.append(bagOfWords[j].substring(startingIndex));
                                lineSpaceCounter = lineLength - (bagOfWords[j].substring(startingIndex)).length();
                                wordLength = 0;
                                if (lineSpaceCounter > 2) {

                                    text.append('\s');
                                    wordLength = 0;
                                    lineSpaceCounter -= 1;

                                }
                                else {
                                    lineSpaceCounter = lineLength;
                                    text.append('\n');
                                }
                            }
                            else if (wordLength == lineLength) {
                                //for situations when the rest of the world fits the whole line completely
                                text.append(bagOfWords[j].substring(startingIndex) + "\n");
                                wordLength -= wordLength;
                                lineSpaceCounter = lineLength;
                            }
                            else if (wordLength > lineSpaceCounter) {
                                lineSpaceCounter = lineLength;
                                endingIndex = startingIndex + (lineSpaceCounter - 1);
                            }
                        }
                    }
                }
            }
            finalText.append(text.toString().trim());
            if (i < (paragraphs.length - 1)) {
                finalText.append('\n');
            }
            text = new StringBuilder();
            lineSpaceCounter = lineLength;
        }
        return (finalText.toString());
    }
}