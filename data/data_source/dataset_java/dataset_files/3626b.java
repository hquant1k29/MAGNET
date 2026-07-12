public class GPTCloneBench  {

 public void type (String text)  {
	
    char c;
		 
    for (int i = 0;
		 i < text.length();
		 i++)  {
		
        c = text.charAt(i);
			
        if (c <= 31 || c == 129)  {
			
            pressSpecialKey(c);
				
        
			}
        else  {
			
            typeAlphanumericCode(c);
				
        
			}
    
		}

	}


}