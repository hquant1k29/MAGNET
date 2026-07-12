public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "harikrishnan";
		
    String s2 = s.chars().mapToObj(c -> (char) c).map(String::valueOf).distinct().collect(Collectors.joining());
		
    System.out.println(s2);
		

	}


}