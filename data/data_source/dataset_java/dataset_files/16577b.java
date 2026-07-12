public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "harikrishnan";
		
    StringBuffer result = new StringBuffer();
		
    s.chars().distinct().forEach(c -> result.append((char)c));
		
    System.out.println(result);
		

	}


}