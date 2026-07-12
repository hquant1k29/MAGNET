public class GPTCloneBench  {

private static char findFirstCharacter(String s)  {
	
    for(char ch: s.toCharArray()) {
		
        if(s.indexOf(ch)==s.lastIndexOf(ch))
            return ch;
			
    
		}
    return '_';
		

	}


}