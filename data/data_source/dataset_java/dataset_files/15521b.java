public class GPTCloneBench  {

public void runType(String text) {
	
    for(Character c : text.chars().mapToObj(c -> (char) c).collect(Collectors.toList())) {
		
        if (c <= 31 || c == 129) pressControlKey(c);
			
        else typeAsciiCode(c);
			
    
		}

	}


}