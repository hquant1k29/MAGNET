public class GPTCloneBench  {

public static String myTrim (String src, String list)  {
	
    String result = "";
		
    for (int i = 0;
		 i < src.length ();
		 i++)  {
		
        int k = 0;
			
        for (;
			 k < list.length ();
			 k++)  {
			
            if (src.charAt(i) == list.charAt(k))
                break;
				
        
			}
        if (k == list.length())
            result += src.charAt(i);
			
    
		}
    return result;
		

	}


}