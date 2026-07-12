public class GPTCloneBench  {

// 1. 
public static void main (String...a)  {
	
    System.out.print ("Please enter your text here!: ");
		
    Scanner input = new Scanner (System.in);
		
    String enteredString = input.nextLine ();
		
    int arraySize = 256;
		
    int letterCounts[] = new int[arraySize];
		    for (int i = 0;
		 i < enteredString.length ();
		 i++)  {
		
        letterCounts[enteredString.charAt(i)]++;
			
    
		}    for (int i = 0;
		 i < arraySize;
		 i++)  {
		
        char character = (char) i;
			
        if (letterCounts[i] > 0)  {
			
            if (letterCounts[i] == 1)  {
				
                System.out.print (character);
					
            
				} else  {
				
                System.out.print (character + "" + letterCounts[i]);
					
            
				}
        
			}
    
		}

	}


}