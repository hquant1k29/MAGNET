public class GPTCloneBench  {

static String encrypt (String data)  {
	
    StringBuilder returned = new StringBuilder();
		
    for (char h : data.toCharArray())  {
		
        char newChar = h >= 'a' && h <= 'y' ? (char)(h+1) : h == 'z' ? 'a' : h;
			
        returned.append(newChar);
			
    
		}
    return returned.toString();
		

	}


}