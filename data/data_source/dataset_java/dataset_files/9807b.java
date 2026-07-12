public class GPTCloneBench  {

public String makeStringsEqual (String str, String keyword)  {
	
    if (str.length () > keyword.length ())  {
		
        StringBuilder result = new StringBuilder();
			
        for (int i = 0;
			 i < str.length ();
			 i ++)  {
			
            if (str.charAt (i) != ' ')  {
				
                result.append (keyword.charAt (i % keyword.length ()));
					
            
				} else  {
				
                result.append (" ");
					
            
				}
        
			}
        return result.toString();
			
    
		}
    return "";
		

	}


}