public class GPTCloneBench  {

 public static String join (String seperator, String... arguments) 
 {
	
    if (arguments.length == 0) return "";
		
    
     String concatString = "";
		 
    
    for (String str: arguments)  {
		 
        concatString += (str + seperator);
			 
     
		} 
    
    return concatString.substring(0, concatString.length() - seperator.length());
		 

	} 


}