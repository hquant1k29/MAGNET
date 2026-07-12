public class GPTCloneBench  {

public static void main (String [] args)  {
	 
    Scanner input = new Scanner (System.in);
		
    System.out.println("Enter element size: ");
		
    int size = input.nextInt();
		
    int[] list1Array = new int[size];
		
    for (int i = 0;
		 i < size;
		 i ++)  {
		
        System.out.println("Enter number " + (i+1) + ": ");
			
        list1Array[i] = input.nextInt();
			
    
		}
    System.out.println("The entered numbers are: " +Arrays.toString(list1Array));
		

	}


}