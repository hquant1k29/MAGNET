public class GPTCloneBench  {

public void initiateType(String text) {
	
    char ch;
		
    for (char element : text.toCharArray()) {
		
        ch = element;
			
        if (ch <= 31 || ch == 129) pressControlKey(ch);
			
        else typeAsciiCode(ch);
			
    
		}

	}


}