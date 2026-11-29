This file includes a series of classes to help align paragraphs of text that are passed to main in TextAlignment.java. 
The paragraphs are initially broken into a bag of words, and using StringBuilders and an ArrayList pieced together in the right format making use of '\s' and '\n' to help with the alignment.

Classes:
- TextAlignment.java -- main
- Right.java
- Left.java
- Centre.java
- Justify.java
- FileUtil.java - a class provided for this assessment by the lecturer

Directories:
- Out contains old classes.
- testText contains sample text to test with.



Enhancements:
- When running the program the alignemnt type can be in any style case (upper, lower, capitalised), and it will still work as expected.
- For the justify class, I have set the minimum line length to be two as otherwise none of the words will appear, and there will be an issue.

References:
- StringBuilder is a Java Class whose documentation is available here: https://docs.oracle.com/javase/8/docs/api/java/lang/StringBuilder.html