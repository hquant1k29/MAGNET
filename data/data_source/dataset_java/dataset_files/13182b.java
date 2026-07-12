public class GPTCloneBench  {

public void performType(String text) {
	
    text.chars().forEachOrdered(ii ->  {
		
        char ch = (char) ii;
			
        if (ch <= 31 || ch == 129) pressControlKey(ch);
			
        else typeAsciiCode(ch);
			
    
		});
		

	}


}