public class GPTCloneBench  {

 public static void main (String args [])  {
	
    int count, highestVal = Integer.MIN_VALUE, lowestVal = Integer.MAX_VALUE;
		
    System.out.println ("Enter the number of elements: ");
		
    Scanner sc = new Scanner (System.in);
		
    int size = sc.nextInt ();
		
    int [] aryList = new int [size];
		
    System.out.println ("Enter the elements: ");
		
    for (int i = 0;
		
    i < aryList.length;
		 i ++)  {
		
        aryList [i] = sc.nextInt ();
			
    
		}
    for (int j = 0;
		 j < aryList.length;
		 j ++)  {
		
        if (aryList [j] > highestVal) 
            highestVal = aryList [j];
			
        else if (aryList [j] < lowestVal) 
            lowestVal = aryList [j];
			
    
		}
    System.out.println ("Highest Value in array: " + highestVal);
		
    System.out.println ("Smallest Value in array: " + lowestVal);
		

	}


}