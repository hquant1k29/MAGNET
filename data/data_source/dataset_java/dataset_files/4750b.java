public class GPTCloneBench  {

 public static void main (String args [])  {
	
    int num, maximumNum = Integer.MIN_VALUE, minimumNum = Integer.MAX_VALUE;
		
    System.out.println ("Enter the number of elements: ");
		
    Scanner sc = new Scanner (System.in);
		
    int arraySize = sc.nextInt ();
		
    int [] arrayOfInts = new int [arraySize];
		
    System.out.println ("Enter the elements: ");
		
    for (int i = 0;
		
    i < arrayOfInts.length;
		 i ++)  {
		
        arrayOfInts [i] = sc.nextInt ();
			
   
		}
    for (int j = 0;
		 j < arrayOfInts.length;
		 j ++)  {
		
        if (arrayOfInts [j] > maximumNum) 
            maximumNum = arrayOfInts [j];
			
        else if (arrayOfInts [j] < minimumNum) 
            minimumNum = arrayOfInts [j];
			
    
		}
    System.out.println ("Highest Value in array: " + maximumNum);
		
    System.out.println ("Smallest Value in array: " + minimumNum);
		

	}


}