public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String test = "The quick brown fox jumps over the lazy dog.";
		
    Function<String, Long> count = s -> test.chars().filter(c -> c == s.charAt(0)).count();
		    System.out.printf("A: %d\nO: %d\nSpace: %d\nDot: %d", count.apply("a"), count.apply("o"), count.apply(" "), count.apply("."));
		

	}


}