public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    List < java.lang.Integer > list = new ArrayList < java.lang.Integer > ();
		
    System.out.print ("Enter integers please ");
		
    System.out.println ("(EOF or non-integer to terminate): ");
		
    while (scan.hasNextInt ())  {
		
        list.add (java.lang.Integer.valueOf(scan.nextInt ()));
			
    
		}
    Integer [] nums = list.toArray (new Integer [list.size ()]);
		
    for (int i = 0;
		
    i < nums.length;
		 i ++)  {
		
        System.out.println (nums [i]);
			
    
		}

	}


}