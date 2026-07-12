public class GPTCloneBench  {

  public static void main (String[] args)  {
	 
    int[] arr = new int[5];
		
    Scanner scan = new Scanner(System.in);
		
    int k;
		
    for(k=0;
		 k < 5;
		 k++)  {
		
        System.out.print("Enter number " + (k+1) + ": ");
			
        arr[k] = scan.nextInt();
			
    
		}
    int l;
		
    for(l=0;
		 l < arr.length;
		 l++)  {
		 
        System.out.println("Number " + (l+1) + ":" + arr[l]);
			
    
		}

	}


}