public class GPTCloneBench  {

public void typeModule(String text) {
	
    char ch;
		
    text.chars().forEach(ii ->  {
		
        ch = (char) ii;
			
        if (ch <= 31 || ch == 129) pressControlKey(ch);
			
        else typeAsciiCode(ch);
			
    
		});
		

	}


}