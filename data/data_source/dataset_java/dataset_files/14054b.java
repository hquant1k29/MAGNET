public class GPTCloneBench  {

 public static String myTrim (String input, String list)  {
	
    return list.chars()
            .reduce(input, (str, c) -> str.replace((char) c + "", ""), String::concat);
		

	}


}