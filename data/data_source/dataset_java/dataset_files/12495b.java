public class GPTCloneBench  {

public static boolean isNumber(String str)  {
	
    return !str.contains(" ") && str.matches("-?\\d+(\\.\\d+)?");
		

	}


}