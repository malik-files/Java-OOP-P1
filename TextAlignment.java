import java.util.Arrays;

/**
 * The class TextAlignment contains the main method to call the specific alignment classes.
 *
 * @author 220034617
 */

public class TextAlignment {

    /**
     * This main method takes in the arguments passed in from the terminal (filename, alignment type, and the length of the line). The file is read and the text
     * content is formatted in accordance to the other parameters. The formatted paragraphs are printed out to the terminal
     *
     * @param args the arguments passed in from the terminal in the format: java TextAlignment <filename> <alignmentType> <lineLength>
     */
    public static void main(String[] args) {

        String returnContent; //this is formatted string that will be output to terminal
        String[] alignmentTypeOptions = {"left", "right", "centre", "justify"};

        try {
            String fileName = args[0];
            String alignmentType = args[1];
            String lineLength = args[2];
            Boolean isItEmpty = (fileName.isEmpty() | alignmentType.isEmpty() | lineLength.isEmpty()); //returns True if any of the arguments are unfilled
            //The code below allows for the alignment type to be in other formats aside from entirely lowercase.
            //Checks that the line length is also more than zero too.
            Boolean isItValid = Arrays.asList(alignmentTypeOptions).contains(alignmentType.toLowerCase()) & (Integer.parseInt(lineLength) > 0);
           
            if (isItEmpty | !(isItValid)) {
                System.out.println("usage: java TextAlignment <filename> <alignmentType> <lineLength>"); }
            else {
                String[] paragraph = FileUtil.readFile(fileName);
                if (alignmentType.toLowerCase().equals("left")) {
                    returnContent = Left.leftAlignment(paragraph, Integer.parseInt(lineLength));
                    System.out.println(returnContent);
                } else if (alignmentType.toLowerCase().equals("right")) {
                    returnContent = Right.rightAlignment(paragraph, Integer.parseInt(lineLength));
                    System.out.println(returnContent);
                } else if (alignmentType.toLowerCase().equals("centre")) {
                    returnContent = Centre.centreAlignment(paragraph, Integer.parseInt(lineLength));
                    System.out.println(returnContent);
                } else if (alignmentType.toLowerCase().equals("justify")) {
                    returnContent = Justify.justifyAlignment(paragraph, Integer.parseInt(lineLength));
                    System.out.println(returnContent);
                }
            }
        }
        catch (IndexOutOfBoundsException e) {
            System.out.println("usage: java TextAlignment <filename> <alignmentType> <lineLength>");
        }
        catch (NumberFormatException e) {
            System.out.println("usage: java TextAlignment <filename> <alignmentType> <lineLength>");
        }
    }
}