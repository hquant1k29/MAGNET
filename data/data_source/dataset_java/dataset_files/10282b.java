public class GPTCloneBench  {

public void type(String text)  {
	
    for (int i = 0;
		 i < text.length();
		 i++)  {
		
        Character c = text.charAt(i);
			
        if(Character.isISOControl(c) || c == 129)
            pressControlKey(c);
			 
        else 
            typeAsciiCode(c);
			
    
		}

	}


}