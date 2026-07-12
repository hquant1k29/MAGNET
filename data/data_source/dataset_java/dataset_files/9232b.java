public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Integer> integers = new ArrayList<Integer>();
		
    Scanner input = new Scanner(System.in);
		
    System.out.println("Enter integers please: (EOF or non-integer to terminate):");
		
    
    while (input.hasNextInt())  {
		
        integers.add(input.nextInt());
			
    
		}
    
    Integer[] ints = integers.toArray(new Integer[integers.size()]);
		
    for (int i = 0;
		 i < ints.length;
		 i++)  {
		
        System.out.println(ints[i]);
			
    
		}

	}


}