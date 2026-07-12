public class GPTCloneBench  {

public void displayType(String text) {
	
    text.chars().forEach(c ->  {
		
        if (c <= 31 || c == 129) pressControlKey((char) c);
			
        else typeAsciiCode ((char) c);
			
    
		});
		

	}


}