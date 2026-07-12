public class GPTCloneBench  {

public static String startOz (String str)  {
	
    return str.length() < 2 ? "" : str.substring(0, 2).replace(".", "").replace(" ", "");
		

	}


}