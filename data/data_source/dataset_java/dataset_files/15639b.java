public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.print("Enter numbers: ");
		
    Scanner scanner = new Scanner(System.in);
		
    Queue<Integer> queue = new PriorityQueue<>();
		
    while (scanner.hasNextInt())  {
		
        queue.add(scanner.nextInt());
			
    
		}   
    queue.stream().forEach(System.out::println);
		

	}


}