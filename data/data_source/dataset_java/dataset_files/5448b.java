public class GPTCloneBench  {

public String makeStringsEqual (String str, String keyword)  {
	
    if (str.length () > keyword.length ())  {
		
        String result = "";
			
        for (int i = 0;
			 i < str.length ();
			 i ++)  {
			
            Character c = str.charAt (i);
				
            if (c.equals (' '))  {
				
                result += " ";
					
            
				} else  {
				
                result += keyword.charAt (i % keyword.length ());
					
            
				}
        
			}
    
		}
    return result;
		

	}


}