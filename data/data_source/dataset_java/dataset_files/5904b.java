public class GPTCloneBench  {

public static String myTrim (String input, String list)  {
	
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < input.length ();
		 i++)  {
		
        int k = 0;
			 
        for (;
			 k < list.length ();
			 k++)  {
			
            if (input.charAt(i) == list.charAt(k))  {
				
                break;
					
            
				}
        
			}
        if (k == list.length())  {
			
            sb.append(input.charAt(i));
				
        
			}
    
		}
    return sb.toString();
		

	}


}