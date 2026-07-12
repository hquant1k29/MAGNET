public class GPTCloneBench  {

 public void type(String text) {
	
    char c;
		
    int len = text.length();
		    int i;
		
    for (i = 0;
		 i < len;
		 i++) {
		
        c = text.charAt(i);
			
        if (c <= 31 || c == 129) {
			
            pressControlKey(c);
				
        
			}
        else  {
			
            typeAsciiCode(c);
				
        
			}
    
		}

	}


}