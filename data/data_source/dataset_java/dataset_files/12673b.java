public class GPTCloneBench  {

public void type(String text)  {
	
    for (char ch : text.toCharArray()) {
		
        int asciiValue = (int) ch;
			
        if (asciiValue <= 31 || asciiValue == 129) 
            pressControlKey(ch);
			
        else 
            typeAsciiCode(ch);
			
    
		}

	}


}