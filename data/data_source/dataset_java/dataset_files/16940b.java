public class GPTCloneBench  {

public static void main (String [] args)  {
	
    List<Integer> list = new ArrayList<>();
		
    try (Scanner scan = new Scanner(System.in))  {
		
        System.out.print("Enter numbers: ");
			
        while (scan.hasNextInt())  {
			
            list.add(scan.nextInt());
				
        
			}
    
		}
    list.stream().forEach(System.out::println);
		

	}


}