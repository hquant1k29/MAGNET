public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    s.chars().distinct().forEach(c -> System.out.println((char)c + "" + s.length() - s.replaceAll(((char)c) + "", "").length()));
		

	}


}