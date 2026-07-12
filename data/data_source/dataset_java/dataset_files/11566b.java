public class GPTCloneBench  {

public static void main(String[] args) {
	
    String input = "The quick brown fox jumped over the lazy dog.";
		
    Map<Character, Integer> map = new HashMap<>();
		
    for(char c : input.toCharArray()) {
		
        switch(c) {
			
            case 'A':
            case 'a':
            case 'O':
            case 'o':
            case ' ':
            case '.':
                map.put(c, map.getOrDefault(c,0)+1);
				
        
			}
    
		}

	}


}