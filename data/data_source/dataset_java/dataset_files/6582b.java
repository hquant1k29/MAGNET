public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Integer> list = new ArrayList<>();
		
    System.out.println("Enter integers please: (EOF or non-integer to terminate):");
		
    Scanner input = new Scanner(System.in);
		
    while (input.hasNextInt())  {
		
        list.add(input.nextInt());
			
    
		}
    Integer[] arr = list.toArray(new Integer[0]);
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        System.out.println(arr[i]);
			
    
		}

	}


}