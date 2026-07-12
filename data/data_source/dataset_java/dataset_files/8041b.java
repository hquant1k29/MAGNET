public class GPTCloneBench  {

 public static void main(String [] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int countA = 0;
		
    int countO = 0;
		 
    int countSpace = 0;
		
    int countDot = 0;
		    for (int i = 0;
		 i < test.length();
		 i++)  {
		
        char ch = test.charAt(i);
			
        switch (ch)  {
			
            case 'a':
            case 'A':
                ++countA;
				
                break;
				
            case 'o':
            case 'O':
                ++countO;
				
                break;
				
            case ' ':
                ++countSpace;
				
                break;
				
            case '.':
                ++countDot;
				
                break;
				        
			}
    
		}
    System.out.printf("A: %d\nO: %d\nSpace: %d\nDot: %d\n", countA, countO, countSpace, countDot);
	}


}