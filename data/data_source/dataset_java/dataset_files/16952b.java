public class GPTCloneBench  {

public static void main (String args [])  {
	
    java.util.Scanner scanner = new java.util.Scanner(System.in);
		
    System.out.println("Enter size of array: ");
		
    java.util.List<Integer> list = new ArrayList<>();
		
    int size = scanner.nextInt();
		
    for (int i = 0;
		 i < size;
		 i++)  {
		
        System.out.println("Enter element: ");
			
        list.add(scanner.nextInt());
			
    
		}
    list.stream().sorted().distinct().forEach(System.out::println);
		

	}


}