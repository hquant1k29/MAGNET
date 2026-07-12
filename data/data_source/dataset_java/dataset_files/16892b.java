public class GPTCloneBench  {

 public String makeStringsEqual (String str, String keyword)  {
	
    if (str.length () > keyword.length ())  {
		
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
			
        for (int i = 0;
			
        i < str.length ();
			 i ++)  {
			
            if (str.charAt (i) != ' ')  {
				
                sb.appendCodePoint(keyword.codePointAt (i % keyword.length ()));
					
            
				} else sb.append(" ");
				
        
			}
    
		}
    return sb.toString();
		

	}


}