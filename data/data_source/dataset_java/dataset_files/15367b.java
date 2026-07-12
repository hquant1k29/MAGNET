public class GPTCloneBench  {

public static void main(String[] args) {
	
    System.out.println("Enter number of elements: ");
		
    Scanner sc = new Scanner(System.in);
		
    int n = sc.nextInt();
		
    int arr[] = new int[n];
		
    System.out.println("Enter elements: ");
		
    for(int i=0;
		 i<n;
		 i++) {
		
        arr[i] = sc.nextInt();
			
    
		}
    int[] sortedArray = IntStream.of(arr)
                            .sorted()
                            .toArray();
		
    System.out.println("Maximum: " + sortedArray[n - 1]);
		
    System.out.println("Minimum: " + sortedArray[0]);
		

	}


}