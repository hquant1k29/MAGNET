public class GPTCloneBench  {

public static void countString (String str)  {
	
    if (str != null)  {
		
        int length = str.length ();
			
        char ch [] = str.toCharArray ();
			
        Arrays.sort (ch);
			
        Integer prev = null;
			
        int count = 0;
			
        for(char one : ch)  {
			
            if(null != prev && !prev.equals(one))  {
				
                System.out.println("Number of Occurrence of '" + prev + "' is: " + count);
					 
                prev = one;
					
                count = 0;
					
            
				}
            count++;
				
            prev = one;
				
        
			}
        
        if(count > 0)  {
			
            System.out.println("Number of Occurrence of '" + prev + "' is: " + count);
				 
        
			}
    
		}

	}


}