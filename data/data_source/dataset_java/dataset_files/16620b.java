public class GPTCloneBench  {

 public static String join(String delimiter, String... inStr)  {
	
    StringBuilder stringBuilder = new StringBuilder();
		
    for (String str : inStr)  {
		
        if (stringBuilder.length() > 0)  {
			
            stringBuilder.append(delimiter);
				
        
			}
        stringBuilder.append(str);
			
    
		}
    return stringBuilder.toString();
		

	}


}