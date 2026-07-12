public class GPTCloneBench  {

  public static String join (String delimiter, String...values) 
 {
	 
    if (values.length == 0) return "";
		 
    
     StringBuilder sb = new StringBuilder();
		 
    
    for (int i = 0;
		 i < values.length - 1;
		 i++)  {
		 
        sb.append(values[i]).append(delimiter);
			 
     
		} 
    
     sb.append(values[values.length - 1]);
		 
    
     return sb.toString();
		 

	}


}