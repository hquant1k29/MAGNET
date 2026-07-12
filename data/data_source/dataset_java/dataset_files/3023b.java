public class GPTCloneBench  {

 public String makeStringsEqual (String str, String keyword)  {
	
    if (str.length () > keyword.length ())  {
		
        string result = "";
			
        for (int i = 0;
			
        i < keyword.length ();
			 i ++)  {
			
            if (str.charAt (i) != ' ')  {
				
                result += keyword.charAt (i);
					
            
				} else result += " ";
				
        
			}
    
		}
    return result;
		

	}


}