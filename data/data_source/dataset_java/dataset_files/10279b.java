public class GPTCloneBench  {

static String removeDuplicates7(String s)  {
	
    StringBuffer sb = new StringBuffer();
		
    s.chars().distinct().forEach(c -> sb.append((char)c));
		
    return sb.toString();
		

	}


}