public class GPTCloneBench  {

public void typeRoutine(String text) {
	
    IntStream.range(0, text.length()).mapToObj(text::charAt).forEach(c ->  {
		
        if (c <= 31 || c == 129) pressControlKey(c);
			
        else typeAsciiCode(c);
			
    
		});
		

	}


}