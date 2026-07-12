public class GPTCloneBench  {

 public static String camelCaser (String str)  {
	
    str = str.toLowerCase();
		
    String [] words = str.split ("_");
		
    String res = "";
		
    for (int i = 0;
		 i<words.length;
		 i++)  {
		
        String word = words [i];
			
        if (! word.equals(""))  {
			
            String capitalized = word.substring(0,1).toUpperCase();
				
            res += capitalized + word.substring(1);
				
        
			}
    
		}
    return res;
		

	}


}