public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner input = new Scanner(System.in);
		
    List<Integer> numbers = new LinkedList<>();
		
    System.out.println("Enter your list of numbers: ");
		
    while (input.hasNextInt())  {
		
        numbers.add(input.nextInt());
			
    
		}
    Integer[] array = numbers.toArray(new Integer[0]);
		
    for(Integer num : array)  {
		
        System.out.println(num);
			
    
		}

	}


}