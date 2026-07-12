public class GPTCloneBench  {

public static void main(String[] args)  {
	
    ArrayList<Integer> list = new ArrayList<>();
		
    System.out.println("Enter integers please: (EOF or non-integer to terminate):");
		
    
    Scanner in = new Scanner(System.in);
		
    while(in.hasNextInt())  {
		
        list.add(in.nextInt());
			
    
		}
    
    Integer[] array = list.toArray(new Integer[list.size()]);
		
    for(Integer x : array)  {
		
        System.out.println(x);
			
    
		}

	}


}