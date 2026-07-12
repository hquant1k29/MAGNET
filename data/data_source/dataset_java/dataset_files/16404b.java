public class GPTCloneBench  {

 public static void main (String args [])  {
	
    System.out.println("Enter the number of elements: ");
		
    int[] arr = IntStream.range(0, new Scanner(System.in).nextInt()).map(i ->  {
		
        System.out.print("Enter element: ");
			
        return new Scanner(System.in).nextInt();
			
    
		}).toArray();
		
    IntSummaryStatistics stats = IntStream.of(arr).summaryStatistics();
		
    System.out.printf("Highest Value: %d\tSmallest Value: %d\n", stats.getMax(), stats.getMin());
		

	}


}