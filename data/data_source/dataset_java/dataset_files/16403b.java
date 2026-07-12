public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumps over the lazy dog.";
		
    int countA = test.split("(?i)a", -1).length - 1;
		
    int countO = test.split("(?i)o", -1).length - 1;
		
    int countSpace = test.split(" ", -1).length - 1;
		
    int countDot = test.split("\\.", -1).length - 1;
		
    System.out.printf ("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countA, "O: ", countO, "Space: ", countSpace, "Dot: ", countDot);
		

	}


}