public class GPTCloneBench  {

 public static String join(String delimiter, String... inStr)  {
	
    StringJoiner stringJoiner = new StringJoiner(delimiter);
		
    for (String str : inStr)  {
		
        stringJoiner.add(str);
			
    
		}
    return stringJoiner.toString();
		

	}


}