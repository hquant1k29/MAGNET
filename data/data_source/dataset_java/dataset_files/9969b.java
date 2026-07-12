public class GPTCloneBench  {

public static String join (String [] r, String d)  {
	 
    if (r.length == 0) return "";
		
    
    String str = r[0];
		
    for (int i = 1;
		 i < r.length;
		 i++)  {
		
        str = str.concat(d + r[i]);
			
    
		}
    
    return str;
		

	}


}