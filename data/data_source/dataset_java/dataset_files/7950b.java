public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    int size;
		
    Scanner input = new Scanner (System.in);
		
    System.out.println ("Enter element size: ");
		
    size = input.nextInt ();
		
    int [] list1Array = new int [size];
		
    int x;
		
    for (x = 0;
		 x < size;
		 x++)  {
		
        System.out.println ("Enter number");
			
        list1Array [x] = input.nextInt();
			
        
		}
    System.out.println (Arrays.toString(list1Array));
		

	}


}