public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scanner = new Scanner(System.in);
		
    Vector<Integer> vector = new Vector<>();
		
    System.out.println("Enter numbers: ");
		
    while (scanner.hasNextInt())  {
		
        vector.add(scanner.nextInt());
			
    
		}
    Integer[] array = vector.toArray(new Integer[0]);
		
    for(Integer number: array)  {
		
        System.out.println(number);
			
    
		}

	}


}