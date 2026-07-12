public class GPTCloneBench  {

public static void main (String args [])  {
	
    int quantity, highestNumber = Integer.MIN_VALUE, lowestNumber = Integer.MAX_VALUE;
		
    System.out.println ("Enter the number of elements: ");
		
    Scanner input = new Scanner (System.in);
		
    int [] list = new int [input.nextInt ()];
		
    System.out.println ("Enter the elements: ");
		
    for (int m = 0;
		
    m < list.length;
		 m ++)  {
		
        int next = input.nextInt ();
			
        list [m] = next;
			
    
		}
    for (int n = 0;
		
    n < list.length;
		 n ++)  {
		
        if (list [n] > highestNumber) highestNumber = list [n];
			
        else if (list [n] < lowestNumber) lowestNumber = list [n];
			
    
		}
    System.out.println ("Biggest Value in array: " + highestNumber);
		
    System.out.println ("Lowest Value in array: " + lowestNumber);
		

	}


}