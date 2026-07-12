public class GPTCloneBench  {

public static int countLines(String str)  {
	
    if (str == null || str.isEmpty())
        return 0;
		    return (str.length() - str.replace("\n", "").length()) + 1;
		

	}


}