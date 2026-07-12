public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Integer> list = new ArrayList<Integer>();
		
    System.out.println("Enter integers please: (EOF or non-integer to terminate):");
		
    Scanner read = new Scanner(System.in);
		
    while(read.hasNextInt())  {
		
        list.add(read.nextInt());
			
    
		}
    Integer[] a = new Integer[list.size()];
		
    list.toArray(a);
		
    for(Integer i: a)  {
		
        System.out.println(i);
			
    
		}

	}


}