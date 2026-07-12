public class GPTCloneBench  {

 public String startOz (String str)  {
	
    String result = "";
		
    if(!str.isEmpty() && str.charAt(0) == 'o') result += "o";
		
    if(str.length() > 1 && str.charAt(1) == 'z') result += "z";
		
    return result;
		

	}


}