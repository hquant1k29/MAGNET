public class GPTCloneBench  {

 static String encrypt(String data)  {
	
    StringBuilder result = new StringBuilder();
		
    for (char h : data.toCharArray())  {
		
        result.append(h >= 'a' && h <= 'y' ? (char) (h + 1) : h == 'z' ? 'a' : h);
			
    
		}
    return result.toString();
		

	}


}