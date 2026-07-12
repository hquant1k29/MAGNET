public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "harikrishnan";
		
    String s2 = s.chars().distinct().mapToObj(c -> String.valueOf((char)c)).collect(Collectors.joining());
		
    System.out.println(s2);
		

	}


}