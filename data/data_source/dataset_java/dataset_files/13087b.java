public class GPTCloneBench  {

public static String join(String separator, String... values)  {
	
    if (values == null || values.length == 0) return "";
		
    String str = values[0];
		
    for (int i = 1;
		 i < values.length;
		 i++)  {
		
        str += (separator + values[i]);
			
    
		}
    return str;
		

	}


}