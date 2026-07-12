public class GPTCloneBench  {

 public String startOz (String str)  {
	 
    String result = "";
		 
  
    if (str.length() >= 1 && str.charAt(0) == 'o')  {
		 
        result = "O";
			 
    
		} 
    if (str.length() >= 2 && str.charAt(1) == 'z')  {
		 
        result += "Z";
			 
    
		} 
  
    return result;
		 

	} 


}