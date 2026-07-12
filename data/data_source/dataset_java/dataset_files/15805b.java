public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String test = "The quick brown fox jumps over the lazy dog.";
		
    long countA = test.chars().filter(c -> c == 'a' || c == 'A').count();
		
    long countO = test.chars().filter(c -> c == 'o' || c == 'O').count();
		
    long countSpace = test.chars().filter(c -> c == ' ').count();
		
    long countDot = test.chars().filter(c -> c == '.').count();
		    System.out.printf("A: %d\nO: %d\nSpace: %d\nDot: %d", countA, countO, countSpace, countDot);
		

	}


}