public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] arr = new int[5];
		
    Scanner scan = new Scanner(System.in);
		
    int i = 0;
		
    while (i < 5)  {
		
        System.out.print("Enter number " + (i + 1) + ": ");
			
        arr[i] = scan.nextInt();
			
        i++;
			
    
		}
    i = 0;
		
    while (i < 5)  {
		
        System.out.println("Number " + (i + 1) + ": " + arr[i]);
			
        i++;
			
    
		}

	}


}