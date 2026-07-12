public class GPTCloneBench  {

  public static void main(String[] args)  {
	 
    int[] arr = new int[5];
		
    Scanner input = new Scanner(System.in);
		
    for(int i=0;
		  i < arr.length;
		 i++)  {
		
        System.out.print("Enter number " + (i+1) + ": ");
			
        arr[i] = input.nextInt();
			
    
		}
    for(int j=0;
		 j < arr.length;
		 j++)  {
		
        System.out.println("Number " + (j+1) + ": " +  arr[j]);
			
    
		}

	}


}