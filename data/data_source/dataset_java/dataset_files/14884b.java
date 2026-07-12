public class GPTCloneBench  {

public static void main(String[] args) {
	
    String input = "The quick brown fox jumped over the lazy dog.";
		
    int countA, countO, countSpace, countDot;
		
    countA = input.length() - input.replace("A", "").replace("a","").length();
		
    countO = input.length() - input.replace("O", "").replace("o","").length();
		
    countSpace = input.length() - input.replace(" ", "").length();
		
    countDot = input.length() - input.replace(".", "").length();
		    System.out.printf ("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countA, "O: ", countO, "Space: ", countSpace, "Dot: ", countDot);
		

	}


}