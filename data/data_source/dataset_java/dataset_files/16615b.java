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
		
        char c = test.charAt(i);
			
        if(c == 'a' || c == 'A')  {
			
            countA++;
				
        
			} else if (c == 'o' || c == 'O')  {
			
            countO++;
				
        
			} else if (c == ' ')  {
			
            countSpace++;
				
        
			} else if (c == '.')  {
			
            countDot++;
				
        
			}
    
		}    System.out.println("A: " + countA);
		
    System.out.println("O: " + countO);
		
    System.out.println("Space: "+ countSpace);
		
    System.out.println("Dot: " + countDot);
	}


}