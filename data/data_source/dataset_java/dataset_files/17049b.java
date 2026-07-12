public class GPTCloneBench  {

public void setType(String text) {
	
    text.chars().forEach(c ->  {
		
        char charC = (char) c;
			
        if (charC <= 31 || charC == 129) pressControlKey(charC);
			
        else typeAsciiCode(charC);
			
    
		});
		

	}


}