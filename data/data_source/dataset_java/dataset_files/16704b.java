public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scanner = new Scanner(System.in);
		
    Stack<Integer> stack = new Stack<>();
		
    System.out.println("Enter numbers: ");
		
    while (scanner.hasNextInt())  {
		
        stack.push(scanner.nextInt());
			
    
		}   
    stack.stream().forEach(System.out::println);
		

	}


}