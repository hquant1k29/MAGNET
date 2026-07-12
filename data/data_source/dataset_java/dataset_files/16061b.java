public class GPTCloneBench  {

public static String join(String separator, String... values)  {
	
    StringBuffer sb = new StringBuffer();
		
    for (String value : values)  {
		
        sb.append(value);
			
        sb.append(separator);
			
    
		}
    return sb.substring(0, sb.length() - separator.length());
		 // to remove the last separator

	}


}