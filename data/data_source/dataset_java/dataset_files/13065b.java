public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int arr[] = new int[5];
		
    Scanner scan = new Scanner(System.in);
		
    
    Arrays.setAll(arr, i ->  {
		
        System.out.print("Enter number " + (i + 1) + ": ");
			
        return scan.nextInt();
			
    
		});
		
    
    Arrays.stream(arr)
        .forEach(n -> System.out.println("Number " + (Arrays.asList(arr).indexOf(n) + 1) + ": " + n));
		

	}


}