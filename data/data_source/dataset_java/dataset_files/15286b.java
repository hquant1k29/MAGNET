public class GPTCloneBench  {

 public String startOz (String str)  {
	
    if (str == null || str.length() < 1) 
        return "";
		     String result = "";
		 
      
    if (str.charAt(0) == 'o')  
        result = "o";
		 
      
    // Check for z 
    if (str.length() > 1 &&  
        str.charAt(1) == 'z')  
        result += "z";
		 
      
    return result;
		 

	}


}