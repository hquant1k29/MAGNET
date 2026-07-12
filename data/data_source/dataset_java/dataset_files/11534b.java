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
		
        if (test.charAt(i) == 'A' || test.charAt(i) == 'a')  {
			
            countA++;
				 
        
			}
        else if (test.charAt(i) == 'O' || test.charAt(i) == 'o')  {
			
            countO++;
				
        
			}
        else if (test.charAt(i) == ' ')  {
			
            countSpace++;
				
        
			}
        else if (test.charAt(i) == '.')  {
			
            countDot++;
				 
        
			}
    
		}    System.out.printf("A: %d\n", countA);
		
    System.out.printf("O: %d\n",countO);
		
    System.out.printf("Space: %d\n",countSpace);
		
    System.out.printf("Dot: %d\n",countDot);
	}


}