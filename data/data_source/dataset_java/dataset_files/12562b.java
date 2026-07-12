public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    System.out.println(s.chars().boxed().collect(java.util.stream.Collectors.groupingBy(java.util.function.Function.identity(), java.util.stream.Collectors.counting())));
		

	}


}