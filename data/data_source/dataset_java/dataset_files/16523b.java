public class GPTCloneBench  {

public void type(String text)  {
	
    int index = 0;
		
    while(index < text.length())  {
		
        int charValue = text.charAt(index);
			
        if(0 <= charValue && charValue <= 31 || charValue == 129) 
            pressControlKey((char) charValue);
			
        else
            typeAsciiCode((char) charValue);
			
        index++;
			
    
		}

	}


}