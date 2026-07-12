public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] arr = new int[5];
		
    Scanner scan = new Scanner(System.in);
		
    for (int i = 1;
		 i <= 5;
		 i++)  {
		
        System.out.print("Enter number " + i + ": ");
			
        arr[i-1] = scan.nextInt();
			
    
		}
    for (int i = 1;
		 i <= 5;
		 i++) System.out.println("Number " + i + ": " + arr[i-1]);
		

	}


}