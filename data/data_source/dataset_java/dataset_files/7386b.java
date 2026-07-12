public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scan = new Scanner(System.in);
		
    ArrayList<Integer> enteredNums = new ArrayList<>();
		
    System.out.println("Enter integers please: (EOF or non-integer to terminate):");
		
    while (scan.hasNextInt())  {
		
        enteredNums.add(scan.nextInt());
			
    
		}
    Integer[] nums = new Integer[enteredNums.size()];
		
    enteredNums.toArray(nums);
		
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        System.out.println(nums[i]);
			
    
		}

	}


}