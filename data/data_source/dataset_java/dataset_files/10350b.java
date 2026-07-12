public class GPTCloneBench  {

public static void main (String [] args)  {
	    String test = "The quick brown fox jumped over the lazy dog.";
		
    int countA = test.length() - test.replace("a", "").length() + test.length() - test.replace("A", "").length();
		
    int countO = test.length() - test.replace("o", "").length() + test.length() - test.replace("O", "").length();
		
    int countSpace = test.length() - test.replace(" ", "").length();
		
    int countDot = test.length() - test.replace(".", "").length();
		    System.out.printf ("A: %d\nO: %d\nSpace: %d\nDot: %d", countA, countO, countSpace, countDot);
		

	}


}