public class GPTCloneBench  {

 public static String startOz(String str)  {
	 
     String result = "";
		 
     if (str.length() >= 1 && str.charAt(0)=='o') 
       result = result + str.charAt(0);
		
     if (str.length()>=2 && str.substring(1,2).equals("z")) 
       result = result + str.charAt(1);
		
     return result;
		 

	}


}