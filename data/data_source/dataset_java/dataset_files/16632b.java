public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int arr[] = new int[5];
		
    Scanner scan = new Scanner(System.in);
		
    
    IntStream.range(0, 5)
        .forEach(i ->  {
		
            arr[i] = scan.nextInt();
			
            System.out.println("Number " + (i + 1) + ": " + arr[i]);
			
        
		});
		

	}


}