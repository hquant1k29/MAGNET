public class GPTCloneBench  {

public static String join(String separator, String... values)  {
	
    StringBuilder sb = new StringBuilder();
		
    for (String value : values)  {
		
        if (sb.length() > 0)  {
			
            sb.append(separator);
				
        
			}
        sb.append(value);
			
    
		}
    return sb.toString();
		

	}


}