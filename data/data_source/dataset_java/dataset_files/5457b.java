public class GPTCloneBench  {

public String makeStringsEqual (String str, String keyword)  {
	
    if (str.length () > keyword.length ())  {
		
        string result = "";
			
        
        int index = 0;
			
        for (int i = 0;
			
        i < keyword.length ();
			 i ++)  {
			
            if (str.charAt (i) != ' ')  {
				
                result += keyword.charAt (index);
					
                index++;
					
            
				} else result += " ";
				
        
			}
    
		}
    return result;
		

	}


}