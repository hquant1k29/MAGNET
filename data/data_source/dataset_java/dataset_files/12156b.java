public class GPTCloneBench  {

public void typeFunction(String text) {
	
    text.chars().mapToObj(c ->    (char) c).forEach(c ->  {
		
        if (c <= 31 || c == 129) pressControlKey(c);
			
        else typeAsciiCode(c);
			
    
		});
		

	}


}