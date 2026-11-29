/**
 * This class exists to encapsulate the left alignment method.
 *
 * @author 220034617
 */
public class Left {
    /**
     * This method takes in a series of text paragraphs and left aligns the text making sure not to exceed the line limit
     * . It makes use of a bag of words approach where each word is broken off and the new sentences are re-pieced together.
     *
     * @param paragraphs a string array read in from a file
     * @param lineLength the length of the paragraph line
     * @return left formatted string
     */
    public static String leftAlignment(String[] paragraphs, int lineLength) {

        int lineCounter = lineLength;
        StringBuilder text = new StringBuilder();
        StringBuilder finalText = new StringBuilder();

        for (int i = 0; i < paragraphs.length; i++) {

            String[] bagOfWords = paragraphs[i].split("[\s]");

            //Builds the sentences word by word. Making sure to keep track of and updates the line length
            for (String s: bagOfWords) {
                if ((lineCounter - s.length()) >= 0) {

                    text.append(s);
                    text.append('\s');
                    lineCounter -= (s.length() + 1);
                    if (lineCounter == 0) {

                        text.append('\n');
                        lineCounter = lineLength; //reset linecounter

                    }
                }
                    else {
                        if (lineCounter == lineLength) {

                            text.append(s + '\s');
                            
                        }
                        else {
                            text.append('\n' + s + '\s');
                        }
                        //reset linecounter
                        lineCounter = lineLength - s.length() - 1; //Updates the lineCounter
                    }
            }
            finalText.append(text.toString().trim());
            if (i < (paragraphs.length - 1)) {
                finalText.append('\n');
            }
            text = new StringBuilder();
            lineCounter = lineLength;
        }
        return (finalText.toString());
    }
}
