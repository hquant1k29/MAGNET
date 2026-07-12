public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner sc = new Scanner(System.in);
		
    System.out.println("Enter a string:");
		
    String stringInput = sc.nextLine();
		
    IntStream.range(0, stringInput.length()).boxed().collect(Collectors.toMap(i -> stringInput.charAt(i), i -> 1, Integer::sum)).entrySet().forEach(System.out::println);
		

	}


}