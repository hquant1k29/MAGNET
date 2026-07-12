public class GPTCloneBench  {

 public String startOz(String str)  {
	
    if (str.length() > 1 && str.substring(0, 2).equals("oz"))
    return "oz";
		
    else if (str.startsWith("o")) {
		
        return "o";
			
    
		}
    else if (str.length() > 1 && str.charAt(1) == 'z') {
		
        return "z";
			
    
		}
    else  {
		
        return "";
			
    
		}

	}


}