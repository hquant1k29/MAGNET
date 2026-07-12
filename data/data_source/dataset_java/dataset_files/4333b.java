public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner sc = new Scanner(System.in);
		
    List<Integer> integers = new ArrayList<Integer>();
		
    System.out.println("Enter integers please: (EOF or non-integer to terminate):");
		
    while (sc.hasNextInt())  {
		
        integers.add(sc.nextInt());
			
    
		}
    Integer[] array = integers.toArray(new Integer[0]);
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
        System.out.println(array[i]);
			
    
		}

	}


}