public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    System.out.println ("Enter element size: ");
		
    int size = input.nextInt ();
		
    int [] list1Array = new int [size];
		
    int x = 0;
		
    do  {
		
        System.out.println ("Enter number");
			
        list1Array [x] = input.nextInt ();
			
        x++;
			
    
		}
    while (x < size);
		
    System.out.println (Arrays.toString (list1Array));
		

	}


}