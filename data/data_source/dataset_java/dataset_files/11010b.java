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
    int max = Arrays.stream(arr).max().getAsInt();
		
    int min = Arrays.stream(arr).min().getAsInt();
		
    System.out.println("Maximum: " + max);
		
    System.out.println("Minimum: " + min);
		

	}


}