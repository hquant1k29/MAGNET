public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Integer> values = new ArrayList<>();
		
    System.out.println("Enter integers please: (EOF or non-integer to terminate):");
		
    
    Scanner sc = new Scanner(System.in);
		
    while(sc.hasNextInt())  {
		
        values.add(sc.nextInt());
			
    
		}
    
    Integer[] nums = values.toArray(new Integer[0]);
		
    for(Integer i: nums)  {
		
        System.out.println(i);
			
    
		}

	}


}