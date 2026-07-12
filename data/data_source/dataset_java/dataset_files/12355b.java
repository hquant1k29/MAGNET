public class GPTCloneBench  {

static String removeDuplicates10(String s)  {
	
    StringBuffer sb = new StringBuffer();
		
    s.chars().boxed().sorted().distinct().forEach(c -> sb.append((char)c.intValue()));
		
    return sb.toString();
		

	}


}