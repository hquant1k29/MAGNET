public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Integer> numbers = Arrays.stream(args)
            .filter(arg -> arg.matches("\\d+"))
            .map(Integer::valueOf)
            .collect(Collectors.toList());
		    List<String> colors = Arrays.stream(args)
            .filter(arg -> !arg.matches("\\d+"))
            .collect(Collectors.toList());
		    System.out.println("-----Numbers-----");
		
    numbers.forEach(System.out::println);
		
    System.out.println("-----Colors-----");
		
    colors.forEach(System.out::println );
		

	}


}