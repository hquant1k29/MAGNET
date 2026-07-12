public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "harikrishnan";
		
    String s2 = Arrays.asList(s.split("")).stream().distinct().collect(Collectors.joining());
		
    System.out.println(s2);
		

	}


}