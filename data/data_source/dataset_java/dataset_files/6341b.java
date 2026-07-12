public class GPTCloneBench  {

public static String compress (String text)  {
	
    StringBuilder result = new StringBuilder();
		  
    int index = 0;
		
    while (index < text.length ())  {
		
        char c = text.charAt (index);
			
        int count = count (text, index);
			
        if (count == 1) result.append(c);
			
        else result.append(count).append(c);
			
        index += count;
			
    
		}
    return result.toString();
		

	}


}