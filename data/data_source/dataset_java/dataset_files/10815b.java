public class GPTCloneBench  {

 public String startOz (String str)  {
	
    if (str.length() == 0) 
        return "";
		
    else if (str.length() == 1)  {
		
        if (str.charAt(0) == 'o') 
            return "o";
			 
        else
            return "";
			
    
		}
    else if (str.charAt(0) == 'o' && str.charAt(1) == 'z') 
        return "oz";
		
    else if (str.charAt(1) == 'z') 
        return "z";
		
    else
        return "";
		

	}


}