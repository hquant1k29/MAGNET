public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int countA, countO, countSpace, countDot;
		
    countA = countO = countSpace = countDot = 0;
		
    for (char c : test.toLowerCase().toCharArray())  {
		
        if (c == 'a') countA++;
			
        else if (c == 'o') countO++;
			
        else if (c == ' ') countSpace++;
			
        else if (c == '.') countDot++;
			
    
		}
    System.out.printf("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countA, "O: ", countO, "Space: ", countSpace, "Dot: ", countDot);
		

	}


}