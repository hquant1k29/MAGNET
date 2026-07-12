public class GPTCloneBench  {

public static String join(String[] r, String d)  {
	
    if (r.length == 0) return "";
		
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < r.length;
		 i++)  {
		
        sb.append(r[i]);
			
        if (i != r.length - 1)  {
			
            sb.append(d);
				
        
			}
    
		}
    return sb.toString();
		

	}


}