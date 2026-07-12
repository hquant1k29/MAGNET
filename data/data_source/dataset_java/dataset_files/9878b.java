public class GPTCloneBench  {

public static String join (String[] r, String d)  {
	
    if (r.length == 0) return "";
		
    String s = "";
		
    int i;
		
    for (i = 0;
		 i < r.length - 1;
		 i ++)  {
		
        s += r[i] + d;
			
    
		}
    s += r[i];
		
    return s;
		

	}


}