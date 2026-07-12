public class GPTCloneBench  {

public void type(String text)  {
	
    int len = text.length();
		
    for (int i = 0;
		 i < len;
		 i++)  {
		
        char ch = text.charAt(i);
			
        if(ch >= 0 && ch <= 31 || ch == 129)  {
			
            pressControlKey(ch);
				
        
			} else  {
			
            typeAsciiCode(ch);
				
        
			}
    
		}

	}


}