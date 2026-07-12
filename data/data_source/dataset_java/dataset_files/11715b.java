public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumps over the lazy dog.";
		
    int countA=StringUtils.countMatches(test.toLowerCase(), 'a');
		
    int countO=StringUtils.countMatches(test.toLowerCase(), 'o');
		
    int countSpace=StringUtils.countMatches(test, ' ');
		
    int countDot=StringUtils.countMatches(test, '.');
		
    System.out.printf ("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countA, "O: ", countO, "Space: ", countSpace, "Dot: ", countDot);
		

	}


}