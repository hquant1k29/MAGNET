public class GPTCloneBench  {

public static int maxBlock(String str)  {
	
    return str.isEmpty() ? 0 : java.util.Arrays.stream(str.split("")).mapToInt(ch -> str.lastIndexOf(ch) - str.indexOf(ch) + 1).max().getAsInt();
		

	}


}