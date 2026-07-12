public class GPTCloneBench  {

 public static void main(String [] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int countA = 0;
		
    int countO = 0;
		 
    int countSpace = 0;
		
    int countDot = 0;
		    for(int i = 0;
		 i < test.length();
		 i++)  {
		
        char a = test.charAt(i);
			
        switch (a)  {
			
            case 'a': 
            case 'A': 
                countA++;
				
                break;
				
            case 'o': 
            case 'O': 
                countO++;
				
                break;
				
            case ' ':
                countSpace++;
				
                break;
				
            case '.':
                countDot++;
				
                break;
				
        
			}
    
		}    System.out.println("A: " + countA);
		
    System.out.println("O: " + countO);
		
    System.out.println("Space: "+ countSpace);
		
    System.out.println("Dot: " + countDot);
	}


}