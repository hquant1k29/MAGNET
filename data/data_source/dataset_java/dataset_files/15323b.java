public class GPTCloneBench  {

 public static String startOz(String str)  {
	 
     if (str.length() >= 2) {
		
        char first = str.charAt(0);
			 
        char second = str.charAt(1);
			 
        if (first == 'o' && second == 'z') 
           return "oz";
			 
        else if (second == 'z') 
           return "z";
			 
        else if (first=='o') 
           return "o";
			 
     
		} 
     return "";
		 

	}


}