public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int countA = 0, countO = 0, countSpace = 0, countDot = 0;
		
    for (char c : test.toUpperCase().toCharArray())
        countA += (c == 'A')? 1 : 0;
		
        countO += (c == 'O')? 1 : 0;
		
        countSpace += (c == ' ')? 1 : 0;
		
        countDot += (c == '.')? 1 : 0;
		
    System.out.printf ("A: %d\nO: %d\nSpace: %d\nDot: %d", countA, countO, countSpace, countDot);
		

	}


}