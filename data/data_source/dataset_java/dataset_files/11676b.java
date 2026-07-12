public class GPTCloneBench  {

public static String join(String separator, String... values)  {
	
    String result = "";
		
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        if (i > 0)  {
			
            result += separator;
				
        
			}
        result += values[i];
			
    
		}
    return result;
		

	}


}