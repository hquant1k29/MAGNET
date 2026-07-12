public class GPTCloneBench  {

public static void main(String[] args)  {
	 
    String input = "AnuvratAnuvra";
		
    input.chars()
        .mapToObj(i -> (char)i).filter(i -> Collections.frequency(
        Arrays.asList(input.split("")), i)>1)
        .collect(Collectors.toSet()).forEach(System.out::println);
		

	}


}