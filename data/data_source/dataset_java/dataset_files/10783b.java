public class GPTCloneBench  {

 private String capitalize (String val)  {
	
    String result = "";
		    for (String word : val.split(" "))  {
		
        if (word.length() > 0)  {
			
            result += Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase() + " ";
				
        
			}
    
		}
    return result.trim();
		

	}


}