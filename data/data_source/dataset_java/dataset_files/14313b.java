public class GPTCloneBench  {

public static String camelCaser (String input)  {
	
    StringBuilder sb = new StringBuilder();
		
    String[] words = input.split("_");
		
    for(String word : words)  {
		
        sb.append(word.substring(0, 1).toUpperCase());
			
        if(word.length() > 1)  {
			
            sb.append(word.substring(1).toLowerCase());
				
        
			}
    
		}
    return sb.toString();
		

	}


}