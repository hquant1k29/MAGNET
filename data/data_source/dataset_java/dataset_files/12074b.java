public class GPTCloneBench  {

 public static String join (String separator, String...values) 
 {
	 
    if (values.length == 0) return "";
		 
    
     String tempString = "";
		 
    
    for (String s: values)  {
		 
        tempString += (s + separator);
			 
     
		} 
    
    return tempString.substring(0, tempString.length() - separator.length());
		 

	} 


}