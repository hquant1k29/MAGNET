public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner input = new Scanner(System.in);
		
    List<Integer> numbers = new ArrayList<>();
		
    System.out.println("Enter your list of numbers: ");
		
    while (input.hasNextInt())  {
		
        numbers.add(input.nextInt());
			
    
		}
    numbers.forEach(System.out::println);
		

	}


}