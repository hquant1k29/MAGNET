public class GPTCloneBench  {

public static String join (String[] r, String d)  {
	
    if (r.length == 0) return "";
		
    StringBuilder sb = new StringBuilder();
		
    int i;
		
    for (i = 0;
		 i < r.length;
		 i++)  {
		
        if (i != r.length - 1)  {
			
            sb.append(r[i]);
				
            sb.append(d);
				
        
			} else  {
			
            sb.append(r[i]);
				
        
			}
    
		}
    return sb.toString();
		

	}


}