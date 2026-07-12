public class GPTCloneBench  {

public static String join(String separator, String... values)  {
	
    StringBuilder sb = new StringBuilder(values[0]);
		
    for (int i = 1;
		 i < values.length;
		 i++)  {
		
        sb.append(separator).append(values[i]);
			
    
		}
    return sb.toString();
		

	}


}