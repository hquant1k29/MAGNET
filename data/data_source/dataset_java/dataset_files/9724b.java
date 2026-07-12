public class GPTCloneBench  {

public String startOz (String str)  {
	
    int length = str.length();
		
    if (length < 1) return "";
		
    if (length == 1) return (str.charAt(0) == 'o') ? "o" : "";
		
    else return (str.substring(0, 2).equals("oz")) ? "oz" : ((str.charAt(0) == 'o') ? "o" : "" + (str.charAt(1) == 'z') ? "z" : "");
		

	}


}