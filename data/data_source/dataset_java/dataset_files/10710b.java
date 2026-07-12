public class GPTCloneBench  {

 public static String join (String sep, String...words)  {
	 
    StringBuilder result = new StringBuilder();
		
    if (words.length == 0) return "";
		 
    
     for (String w: words)  {
		 
        result.append(w);
			 
        result.append(sep);
			 
     
		} 
    
    return result.substring(0, result.length() - sep.length());
		 

	} 


}