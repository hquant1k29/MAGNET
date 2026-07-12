public class GPTCloneBench  {

 public String makeStringsEqual (String str, String keyword)  {
	
    if (str.length () > keyword.length ())  {
		
        StringBuffer sb = new StringBuffer();
			
        for (int i = 0;
			        i < str.length ();
			 i ++)  {
			
            if (str.charAt (i) != ' ')  {
				
                sb.append(keyword.charAt (i % keyword.length ()));
					
            
				} else sb.append(" ");
				
        
			}
    
		}
    return sb.toString();
		

	}


}