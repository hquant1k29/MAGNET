public class GPTCloneBench  {

public static boolean isNumber(String str)  {
	
    return str.chars().allMatch(x -> Character.isDigit(x) || x == '.' || x == '-');
		

	}


}