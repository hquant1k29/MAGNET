public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    long countA, countO, countSpace, countDot;
		
    countA = test.chars().mapToObj(c -> (char) c).filter(ch -> ch == 'a' || ch == 'A').count();
		
    countO = test.chars().mapToObj(c -> (char) c).filter(ch -> ch == 'o' || ch == 'O').count();
		
    countSpace = test.chars().mapToObj(c -> (char) c).filter(ch -> ch == ' ').count();
		
    countDot = test.chars().mapToObj(c -> (char) c).filter(ch -> ch == '.').count();
		
    System.out.printf("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countA, "O: ", countO, "Space: ", countSpace, "Dot: ", countDot);
		

	}


}