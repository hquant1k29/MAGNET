public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.println("Enter size of array: ");
		
    List<Integer> list = new ArrayList<>();
		
    try (java.util.Scanner scanner = new java.util.Scanner(System.in))  {
		
        int size = scanner.nextInt();
			
        for (int i = 0;
			 i < size;
			 i++)  {
			
            System.out.println("Enter element: ");
				
            list.add(scanner.nextInt());
				
        
			}
    
		}
    list.stream().sorted().distinct().forEach(System.out::println);
		

	}


}