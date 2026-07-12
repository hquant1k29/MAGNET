public class GPTCloneBench  {

 public String startOz (String str)  {
	 
  
    if (str.length() == 0)  {
		 
        return "";
			 
    
		} 
  
    String result = "";
		 
    if (str.charAt(0) == 'o')  {
		 
        result = "o";
			 
    
		} 
  
    if (str.length() >= 2 && str.charAt(1) == 'z')  {
		 
        result += "z";
			 
    
		} 
  
    return result;
		 

	} 


}