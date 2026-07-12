public class GPTCloneBench  {

 public static String join (String separator, String...values)
 {
	
    if (values.length== 0)
        return "";
		
    StringBuilder stringBuilder = new StringBuilder();
		
    for (String s : values)
     {
		
        stringBuilder.append(s);
			
        stringBuilder.append(separator);
			
    
		}    return stringBuilder.substring(0, stringBuilder.length()-separator.length());
		

	}


}