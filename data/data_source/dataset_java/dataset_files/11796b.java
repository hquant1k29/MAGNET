public class GPTCloneBench  {

 public static String startOz(String str)  {
	 
     if (str.length() >= 2) {
		 
        if (str.substring(0,2).equalsIgnoreCase("oz")) 
           return "oz";
			 
        if (str.charAt(1) == 'Z') 
           return "z";
			 
        if (str.charAt(0) == 'O') 
           return "o";
			 
     
		} 
     return "";
		 

	}


}