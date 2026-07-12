public class GPTCloneBench  {

  public static void main (String[] args)  {
	 
    int[] arr = new int[5];
		
    Scanner scan = new Scanner(System.in);
		
    int kk;
		
    for(kk=0;
		 kk<arr.length;
		 kk++)  {
		
        System.out.print("Enter number " + (kk+1) + ": ");
			
        arr[kk] = scan.nextInt();
			
    
		}
    int ll;
		
    for(ll=0;
		 ll < arr.length;
		 ll++)  {
		 
        System.out.println("Number " + (ll+1) + ":" + arr[ll]);
			
    
		}

	}


}