public class GPTCloneBench  {

static String shuffle (String text)  {
	
    List<Character> charList = new ArrayList<>();
		
    for(char c : text.toCharArray()) {
		
        charList.add(c);
			
    
		}
    StringBuilder output = new StringBuilder(text.length());
		
    while(charList.size()!=0) {
		
        int randPicker = (int)(Math.random()*charList.size());
			
        output.append(charList.remove(randPicker));
			
    
		}
    return output.toString();
		

	}


}