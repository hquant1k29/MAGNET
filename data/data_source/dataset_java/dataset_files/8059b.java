public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Integer> list = new ArrayList<Integer>();
		
    System.out.println("Enter integers please: (EOF or non-integer to terminate):");
		
    Scanner scanner = new Scanner(System.in);
		
    while (scanner.hasNextInt())  {
		
        list.add(scanner.nextInt());
			
    
		}
    Integer[] array = new Integer[list.size()];
		
    list.toArray(array);
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
        System.out.println(array[i]);
			
    
		}

	}


}