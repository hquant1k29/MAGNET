public class GPTCloneBench  {

public void type(String text)  {
	
    for (int i = 0, n = text.length();
		 i < n;
		 i++)  {
		
        char ch = text.charAt(i);
			
        if (ch <= 31 || ch == 129)
            pressControlKey(ch);
			
        else 
            typeAsciiCode(ch);
			
    
		}

	}


}