public class GPTCloneBench  {

public String startOz(String str)  {
	
    if (str.isEmpty()) return "";
		
    if (str.length() <= 1) return "o".equals(str) ? "o" : "";
		
    String two = str.substring(0,2);
		
    return "oz".equals(two) ? "oz" : "o".equals(two.substring(0,1)) ? "o" : "z".equals(two.substring(1,2)) ? "z" : "";
		

	}


}