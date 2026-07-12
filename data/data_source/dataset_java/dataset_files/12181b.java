public class GPTCloneBench  {

public void processType(String input) {
	
    input.chars().forEach(c ->  {
		
        char cAsChar = (char) c;
			
        if (cAsChar<= 31 || cAsChar == 129) pressControlKey(cAsChar);
			
        else typeAsciiCode(cAsChar);
			
    
		});
		

	}


}