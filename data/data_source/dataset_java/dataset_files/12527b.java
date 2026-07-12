public class GPTCloneBench  {

 public static String join (String seperator, String... arguments) 
 {
	
    if (arguments.length == 0) return "";
		
    StringBuilder sb = new StringBuilder();
		
    for(int i=0;
		 i<arguments.length - 1 ;
		 i++)
     {
		
        sb.append(arguments[i] + seperator);
			
    
		}
    sb.append(arguments[arguments.length - 1]);
		
    return sb.toString();
		

	}


}