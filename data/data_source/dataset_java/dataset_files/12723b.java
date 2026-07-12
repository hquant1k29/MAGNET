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
		
        if (test.charAt(i) == 'a' || test.charAt(i) == 'A')  {
			
            countA++;
				
        
			} else if (test.charAt(i) == 'o' || test.charAt(i) == 'O')  {
			
            countO++;
				
        
			} else if (test.charAt(i) == ' ')  {
			
            countSpace++;
				
        
			} else if (test.charAt(i) == '.')  {
			
            countDot++;
				 
        
			}
    
		}
    System.out.println("A : " + countA);
		
    System.out.println("O : " + countO);
		
    System.out.println("Space : "+ countSpace);
		
    System.out.println("Dot : " + countDot);
	}


}