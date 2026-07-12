public class GPTCloneBench  {

 public static String camelCaser (String str)  {
	
    String [] words = str.split("_");
		
    String result = "";
		
    for (int i = 0;
		 i < words.length;
		 i++)  {
		
        if (!words[i].equals(""))  {
			
            result += Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1);
				
        
			}
    
		}
    return result;
		

	}


}