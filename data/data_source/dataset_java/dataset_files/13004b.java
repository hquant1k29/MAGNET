public class GPTCloneBench  {

public static void main (String args [])  {
	
    Scanner sc = new Scanner(System.in);
		
    int max = Integer.MIN_VALUE;
		 int min = Integer.MAX_VALUE;
		
    System.out.print("Enter array length: ");
		
    int[] arr = new int[sc.nextInt()];
		
    for(int i = 0;
		 i < arr.length;
		 i++) {
		
        System.out.print("Enter element: ");
			
        arr[i] = sc.nextInt();
			
        max = Math.max(max, arr[i]);
			
        min = Math.min(min, arr[i]);
			
    
		}
    System.out.printf("Highest Value: %d\tSmallest Value: %d\n", max, min);
		

	}


}