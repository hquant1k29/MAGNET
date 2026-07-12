public class GPTCloneBench  {

	public static String join(String delimiter, String... strings)  {
	
    StringBuilder builder = new StringBuilder();
		
    if (strings.length == 0) return "";
		
    
    for (int i = 0;
		 i < strings.length - 1;
		 i++)  {
		
        builder.append(strings[i]);
			
        builder.append(delimiter);
			
    
		}
    return builder.append(strings[strings.length - 1]).toString();
		

	}


}