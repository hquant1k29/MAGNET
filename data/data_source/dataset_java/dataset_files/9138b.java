public class GPTCloneBench  {

 public static void main (String args [])  {
	
    int n, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
		
    System.out.println ("Enter the size of the array: ");
		
    Scanner sc = new Scanner (System.in);
		
    int size = sc.nextInt ();
		
    int [] arr = new int [size];
		
    for (int i = 0;
		 i < size;
		 i ++)  {
		
        System.out.println ("Enter the element at position " + i + ": ");
			
        int next = sc.nextInt ();
			
        arr [i] = next;
			
    
		}
    for (int j = 0;
		 j < size;
		 j ++)  {
		
        if (arr [j] > max) max = arr [j];
			
        if (arr [j] < min) min = arr [j];
			
    
		}
    System.out.println ("Highest Value in array: " + max);
		
    System.out.println ("Smallest Value in array: " + min);
		

	}


}