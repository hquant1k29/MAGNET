public class GPTCloneBench  {

 public static void main (String[] args)  {
	
    int n, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
		
    System.out.println ("Specify the size of the array: ");
		
    Scanner sc = new Scanner (System.in);
		
    int size = sc.nextInt ();
		
    int [] arr = new int [size];
		
    System.out.println ("Enter the array values: ");
		
    for (int i = 0;
		 i < size;
		 i ++)  {
		
        int value = sc.nextInt ();
			
        arr [i] = value;
			
    
		}
    for (int j = 0;
		 j < size;
		 j ++)  {
		
        if (arr [j] > max) max = arr [j];
			
        else if (arr [j] < min) min = arr [j];
			
    
		}
    System.out.println ("Highest Value in array: " + max);
		
    System.out.println ("Smallest Value in array: " + min);
		

	}


}