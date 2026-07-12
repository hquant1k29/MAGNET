public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    String [] colors = new String [] {
		"red", "green", "blue"
		};
    int [] values = new int[3];
		
    int [] masks = new int[] {
		0xFF0000, 0xFF00, 0xFF
		};
    int code = 0;
		
    for (int i = 0;
		 i < 3;
		 i++)  {
		
        System.out.println ("Please enter the "+colors[i]+" color. Range [0, 255] only please.");
			
        values[i] = scan.nextInt ();
			
        code |= values[i] << (16 - i * 8);
			
    
		}
    System.out.println ("The code is " + code + ".");
		
    for (int i = 0;
		 i < 3;
		 i++)
        System.out.println ("Your "+colors[i]+" value is: " + ((code & masks[i]) >> (16 - i * 8)));
		

	}


}