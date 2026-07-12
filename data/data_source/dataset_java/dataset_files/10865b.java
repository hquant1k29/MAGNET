public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    System.out.println(java.util.stream.IntStream.range(0, s.length()).boxed().collect(java.util.stream.Collectors.groupingBy(s::charAt, java.util.stream.Collectors.counting())));
		

	}


}