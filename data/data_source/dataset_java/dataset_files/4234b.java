public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scan = new Scanner(System.in);
		
    List<Integer> list = new ArrayList<Integer>();
		
    System.out.println("Enter integers please: (EOF or non-integer to terminate):");
		
    while (scan.hasNextInt())  {
		
        list.add(scan.nextInt());
			
    
		}
    Integer[] ints = list.toArray(new Integer[list.size()]);
		
    for (int i = 0;
		 i < ints.length;
		 i++)  {
		
        System.out.println(ints[i]);
			
    
		}

	}


}