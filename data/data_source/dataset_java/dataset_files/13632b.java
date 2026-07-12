public class GPTCloneBench  {

 public static String join(Object[] objects, String delimiter)  {
	
    StringBuilder sb = new StringBuilder();
		
    for (Object o : objects)  {
		
        sb.append(o);
			
        sb.append(delimiter);
			
    
		}
    return sb.substring(0, sb.length() - delimiter.length());
		

	}


}