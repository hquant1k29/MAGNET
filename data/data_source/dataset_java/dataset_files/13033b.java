public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumps over the lazy dog.";
		
    int countA=test.length() - test.replace("a", "").length() + test.length() - test.replace("A", "").length();
		
    int countO=test.length() - test.replace("o", "").length() + test.length() - test.replace("O", "").length();
		
    int countSpace=test.length() - test.replace(" ", "").length();
		
    int countDot=test.length() - test.replace(".", "").length();
		
    System.out.printf ("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countA, "O: ", countO, "Space: ", countSpace, "Dot: ", countDot);
		

	}


}