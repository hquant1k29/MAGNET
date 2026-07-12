public class GPTCloneBench  {

  public static void main (String[] args)  {
	 
    int[] arr = new int[5];
		
    Scanner sc = new Scanner(System.in);
		
    for(int ii=0;
		 ii < 5;
		 ii++)  {
		
        System.out.print("Enter number " + (ii+1) + ": ");
			
        arr[ii] = sc.nextInt();
			
    
		}
    for(int jj=0;
		 jj < arr.length;
		 jj++)  {
		 
        System.out.println("Number " + (jj+1) + ":" + arr[jj]);
			
    
		}

	}


}