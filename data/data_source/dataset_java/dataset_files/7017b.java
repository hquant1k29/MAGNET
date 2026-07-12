public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Integer> list = new ArrayList<>();
		
    System.out.println("Enter integers please: (EOF or non-integer to terminate):");
		
    
    Scanner scan = new Scanner(System.in);
		
    while(scan.hasNextInt())  {
		
        list.add(scan.nextInt());
			
    
		}
    
    Integer[] arr = new Integer[list.size()];
		
    list.toArray(arr);
		
    for(int i = 0;
		 i < arr.length;
		 i++)  {
		
        System.out.println(arr[i]);
			
    
		}

	}


}