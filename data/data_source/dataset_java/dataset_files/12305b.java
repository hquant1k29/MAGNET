public class GPTCloneBench  {

public static String startOz(String str)  {
	
    return str.length() < 2 ? "" :
           str.startsWith("oz") ? "oz" :
           str.charAt(1) == 'z' ? "z" :
           str.charAt(0) == 'o' ? "o" : "";
		

	}


}