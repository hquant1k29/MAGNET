public class GPTCloneBench  {

 public static void main (String[] args)  {
	 
    int[] arr = new int[5];
		
    Scanner input = new Scanner(System.in);
		
    int m;
		
    for(m=0;
		 m< arr.length;
		 m++)  {
		
        System.out.print("Enter number " + (m+1) + ": ");
			
        arr[m] = input.nextInt();
			
    
		}
    int n;
		 
    for(n=0;
		 n<arr.length;
		 n++)  {
		
        System.out.println("Number " + (n+1) + ": " + arr[n]);
			
    
		}

	}


}