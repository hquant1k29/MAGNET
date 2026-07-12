public class GPTCloneBench  {

 public static int maxBlock(String str)  {
	
	    int maxCounter = 0;
		
	    int counter = 0;
		
	    if (str.length() == 0)  {
		
		return 0;
			
	    
		}
	    for(int i = 1;
		 i < str.length();
		 i++)  {
		
		if (str.charAt(i) == str.charAt(i-1))  {
			
		    counter++;
				
		    if (counter > maxCounter)  {
				
		        maxCounter = counter;
					
		    
				}
		
			} else  {
			
		    counter = 0;
				
		
			}
	    
		}
	    return Math.max(maxCounter, counter) +1;
		

	}


}