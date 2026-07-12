public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String test = "The quick brown fox jumps over the lazy dog.";
		
    int countA = (int)test.chars().filter(ch -> ch == 'a' || ch == 'A').count();
		
    int countO = (int)test.chars().filter(ch -> ch == 'o' || ch == 'O').count();
		
    int countSpace = (int)test.chars().filter(ch -> ch == ' ').count();
		
    int countDot = (int)test.chars().filter(ch -> ch == '.').count();
		
    System.out.printf ("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countA, "O: ", countO, "Space: ", countSpace, "Dot: ", countDot);
		

	}


}