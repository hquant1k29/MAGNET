public class GPTCloneBench  {

 public static String camelCaser (String str)  {
	
    StringBuilder sb = new StringBuilder();
		
    for (String word : str.split("_"))  {
		
        if (!word.isEmpty())  {
			
            sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
				
        
			}
    
		}
    return sb.toString();
		

	}


}