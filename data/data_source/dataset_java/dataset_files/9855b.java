public class GPTCloneBench  {

public static String join (String delimiter, String [] inStr)  {
	
    StringBuilder sb = new StringBuilder ();
		
    for (int i = 0;
		 i < inStr.length;
		 i ++)  {
		
        sb.append (inStr [i]);
			
        if (i != inStr.length -1)
         {
			
            sb.append (delimiter);
				
        
			}
    
		}
    return sb.toString ();
		

	}


}