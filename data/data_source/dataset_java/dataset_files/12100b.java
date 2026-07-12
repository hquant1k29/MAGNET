public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.print("Enter numbers: ");
		
    Scanner scanner = new Scanner(System.in);
		
    Set<Integer> set = new HashSet<>();
		
    while (scanner.hasNextInt())  {
		
        set.add(scanner.nextInt());
			
    
		}   
    set.stream().forEach(System.out::println);
		

	}


}