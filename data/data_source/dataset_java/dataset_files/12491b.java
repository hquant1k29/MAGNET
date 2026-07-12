public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumps over the lazy dog.";
		
    long countA = test.toLowerCase().chars().filter(ch -> ch == 'a').count();
		
    long countO = test.toLowerCase().chars().filter(ch -> ch == 'o').count();
		
    long countSpace = test.chars().filter(ch -> ch == ' ').count();
		
    long countDot = test.chars().filter(ch -> ch == '.').count();
		
    System.out.printf ("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countA, "O: ", countO, "Space: ", countSpace, "Dot: ", countDot);
		

	}


}