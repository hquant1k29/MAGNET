public class GPTCloneBench  {

public static void main (String [] args)  {
	
	String string = "aaabbbbbaccc";
				
	StringBuilder result = new StringBuilder();
			
	int counter = 1;
		
	
	for(int i = 0;
		i < string.length();
		 i++) {
		        char letter = string.charAt(i);
				        for(int j = i+1;
			 j < string.length();
			 j++)
         {
			
            if(letter == string.charAt(j))
             {
				
                counter++;
					
            
				}
            else
             {
				
                break;
					
            
				}
        
			}        result.append(letter);
			
        result.append(Integer.toString(counter));
			
        counter = 1;
			
    
		}    System.out.println("result is = " + result);
		

	}


}