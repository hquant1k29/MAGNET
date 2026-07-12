public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int countA = test.toLowerCase().split("a", -1).length-1;
		
    int countO = test.toLowerCase().split("o", -1).length-1;
		
    int countSpace = test.split(" ", -1).length-1;
		
    int countDot = test.split("\\.", -1).length-1;
		
    System.out.printf ("A: %d\nO: %d\nSpace: %d\nDot: %d", countA, countO, countSpace, countDot);
		

	}


}