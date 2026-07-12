public class GPTCloneBench  {

public static String compress(String text)  {
	
    StringBuilder result = new StringBuilder();
		
    for (int index = 0;
		 index < text.length();
		)  {
		
        char c = text.charAt(index);
			
        int count = count(text, index);
			
        result.append(count == 1 ? c : count + String.valueOf(c));
			
        index += count;
			
    
		}
    return result.toString();
		

	}


}