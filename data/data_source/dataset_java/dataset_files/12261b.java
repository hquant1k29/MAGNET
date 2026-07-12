public class GPTCloneBench  {

public static String join(String separator, String... values)  {
	
    String result = values.length > 0 ? values[0] : "";
		
    for(int i = 1;
		 i < values.length;
		 i++)  {
		
        result = result.concat(separator).concat(values[i]);
			
    
		}
    return result;
		

	}


}