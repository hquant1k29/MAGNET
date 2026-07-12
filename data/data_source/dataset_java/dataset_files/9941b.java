public class GPTCloneBench  {

 public String startOz (String str)  {
	
    if (str == null || str.length() == 0) 
        return "";
		
    else if (str.length() == 1 && str.charAt(0) == 'o') 
        return "o";
		 
    else if (str.length() == 2 && str.charAt(0) == 'o' && str.charAt(1) == 'z') 
        return "oz";
		 
    else if (str.charAt(1) == 'z') 
        return "z";
		 
    else 
        return "";
		

	}


}