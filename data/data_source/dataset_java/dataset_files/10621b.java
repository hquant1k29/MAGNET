public class GPTCloneBench  {

 public static void main (String args [])  {
	
    System.out.println("Enter the number of elements: ");
		
    Scanner sc = new Scanner(System.in);
		
    int[] arr = new int[sc.nextInt()];
		
    IntSummaryStatistics stats = IntStream.range(0, arr.length).map(i ->  {
		
        System.out.print("Enter element: ");
			
        return arr[i] = sc.nextInt();
			
    
		}).summaryStatistics();
		
    System.out.printf("Highest Value: %d\tSmallest Value: %d\n", stats.getMax(), stats.getMin());
		

	}


}