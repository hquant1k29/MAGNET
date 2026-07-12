public class GPTCloneBench  {

public static String startOz (String str)  {
	
    str = str.length() < 2 ? "" : str;
		
    String o = (str.indexOf('o') == 0) ? "o" : "";
		
    String z = (str.indexOf('z') == 1) ? "z" : "";
		
    return o + z;
		

	}


}