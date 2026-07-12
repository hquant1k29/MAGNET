public class GPTCloneBench  {

 public static String camelCaser (String str)  {
	
    String result = "";
		
    String[] words = str.split("_");
		
    for (int i=0;
		 i<words.length;
		 i++)  {
		
        if (words[i].length() > 0)  {
			
            result += Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1);
				
        
			}
    
		}
    return result;
		

	}


}