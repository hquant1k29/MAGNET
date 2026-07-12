public class GPTCloneBench  {

	public static String join (String sep, String... words)  {
	 
    
    if (words.length == 0)
        return "";
		
    
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < words.length - 1;
		 i++)  {
		 
        sb.append(words[i]);
			 
        sb.append(sep);
			 
    
		} 
    sb.append(words[words.length - 1]);
		 
    return sb.toString();
		 

	}


}