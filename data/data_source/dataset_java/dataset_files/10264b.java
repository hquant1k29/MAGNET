public class GPTCloneBench  {

public static String removeAdjacentDuplicates(String str)  {
	
    String out = "" + str.charAt(0);
		
    for (int i = 1;
		 i < str.length();
		 i++)
        if (str.charAt(i) != str.charAt(i - 1))
            out += str.charAt(i);
		
    return out;
		

	}


}