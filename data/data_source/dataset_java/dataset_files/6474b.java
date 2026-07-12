public class GPTCloneBench  {

public static void main (String args [])  {
	
    String userInput, pair, temporary;
		
    char charOne, charTwo;
		
    Scanner scanMe = new Scanner (System.in);
		
    System.out.print ("Enter a String : ");
		
    userInput = scanMe.nextLine ();
		
    int length = userInput.length ();
		
    for (charOne = 'A';
		 charOne <= 'z';
		 charOne ++)  {
		
        for (charTwo = 'A';
			 charTwo <= 'z';
			 charTwo ++)  {
			
            pair = new String (new char []  {
				charOne, charTwo
				});
				
            int pairCount = 0;
				
            for (int i = 0;
				 i < length - 1;
				 i ++)  {
				
                temporary = userInput.substring (i, i + 2);
					
                if (pair.equals (temporary))  {
					
                    pairCount ++;
						
                
					}
            
				}
            if (pairCount > 0)  {
				
                System.out.println ("Pair " + pair + " occurs: " + pairCount + " times.");
					
            
				}
        
			}
    
		}

	}


}