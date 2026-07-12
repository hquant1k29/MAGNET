public class GPTCloneBench  {

 public static void main (String args [])  {
	
    int number, highest = Integer.MIN_VALUE, lowest = Integer.MAX_VALUE;
		
    System.out.println ("Enter the number of elements: ");
		
    Scanner sc = new Scanner (System.in);
		
    int count = sc.nextInt ();
		
    int [] ary = new int [count];
		
    System.out.println ("Enter the elements: ");
		
    for (int i = 0;
		
    i < ary.length;
		 i ++)  {
		
        ary [i] = sc.nextInt ();
			
    
		}
    for (int j = 0;
		 j < ary.length;
		 j ++)  {
		
        if (ary [j] > highest) 
            highest = ary [j];
			
        else if (ary [j] < lowest) 
            lowest = ary [j];
			
    
		}
    System.out.println ("Highest Value in array: " + highest);
		
    System.out.println ("Smallest Value in array: " + lowest);
		

	}


}