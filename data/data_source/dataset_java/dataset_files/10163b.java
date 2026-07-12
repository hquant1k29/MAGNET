public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    long countA=0, countO=0, countSpace=0, countDot=0;
		
    for(char c : test.toCharArray()) {
		
        countA += ('a'==Character.toLowerCase(c))? 1 : 0;
			
        countO += ('o'==Character.toLowerCase(c))? 1 : 0;
			
        countSpace += (' '==c)? 1 : 0;
			
        countDot += ('.'==c)? 1 : 0;
			
    
		}
    System.out.printf ("A: %d\nO: %d\nSpace: %d\nDot: %d", countA, countO, countSpace, countDot);
		

	}


}