public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    LinkedList<Integer> list = new LinkedList<>();
		
    System.out.print ("Enter numbers: ");
		
    while (scan.hasNextInt ())  {
		
        list.add (scan.nextInt ());
			
    
		}
    Integer [] nums = list.toArray (new Integer [0]);
		
    for (Integer num : nums)  {
		
        System.out.println (num);
			
    
		}

	}


}