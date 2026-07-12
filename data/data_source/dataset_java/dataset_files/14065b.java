public class GPTCloneBench  {

public static String join (String[] r, String d)  {
	 
    if (r.length == 0) 
        return "";
		 
      
    String sep = "";
		 
    StringBuilder sb = new StringBuilder();
		 
      
    for (String e : r)  {
		 
        sb.append(sep).append(e);
			 
        sep = d;
			 
    
		} 
    return sb.toString();
		 

	} 


}