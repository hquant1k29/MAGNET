public class GPTCloneBench  {

 public static String startOz(String str)  {
	 
     if (str.startsWith("oz")) 
       return "oz";
		 
     else if (str.length() >= 2 && str.charAt(1) == 'z') 
       return "z";
		 
     else if (str.length() >= 1 && str.charAt(0) == 'o') 
       return "o";
		 
     return "";
		

	}


}