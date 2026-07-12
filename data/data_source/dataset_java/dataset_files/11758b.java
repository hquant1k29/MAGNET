public class GPTCloneBench  {

public static void main (String args [])  {
	
    Scanner sc = new Scanner(System.in);
		
    System.out.println ("Enter the number of elements: ");
		
    int[] vals = new int[sc.nextInt()];
		
    for (int i = 0;
		 i < vals.length;
		 i ++)  {
		
        System.out.println ("Enter element "+ (i+1));
			
        vals[i] = sc.nextInt();
			
    
		}
    Arrays.sort(vals);
		
    System.out.println ("Highest Value in array: " + vals[vals.length - 1]);
		
    System.out.println ("Lowest Value in array: " + vals[0]);
		

	}


}