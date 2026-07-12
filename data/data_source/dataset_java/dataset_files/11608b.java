public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int arr[] = new int[5];
		
    Scanner scan = new Scanner(System.in);
		
    
    Arrays.setAll(arr, i ->  {
		
        System.out.print("Enter number " + (i + 1) + ": ");
			
        return scan.nextInt();
			
    
		});
		
    
    IntStream.range(0, arr.length)
        .forEach(i -> System.out.println("Number " + (i + 1) + ": " + arr[i]));
		

	}


}