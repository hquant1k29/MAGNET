public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    System.out.println ("Enter element size: ");
		
    int size = input.nextInt ();
		
    int [] list1Array = new int [size];
		
    for (int y = 0;
		 y < size;
		 y++)  {
		
        System.out.println ("Enter number");
			
        list1Array [y] = input.nextInt ();
			
    
		}
    System.out.println (Arrays.toString (list1Array));
		

	}


}