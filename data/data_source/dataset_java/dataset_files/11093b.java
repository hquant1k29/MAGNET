public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.println("Enter numbers: ");
		
    Scanner scanner = new Scanner(System.in);
		
    Deque<Integer> deque = new ArrayDeque<>();
		
    while (scanner.hasNextInt())  {
		
        deque.add(scanner.nextInt());
			
    
		}   
    deque.stream().forEach(System.out::println);
		

	}


}