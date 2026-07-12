public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String[] words = "AAABBBBCC".split("");
		
    String output = Arrays.stream(words).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).toString();
		
    System.out.println(output);
		

	}


}