public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    String [] data = new String [] {
		"red", "green", "blue"
		};
    int [] colors = new int[3];
		
    int [] mask = new int[] {
		0xFF0000, 0xFF00, 0xFF
		};
    int code = 0;
		
    for(int i=0;
		i<3;
		i++) {
		
        System.out.println ("Please enter the "+data[i]+" color. Range [0, 255] only please.");
			
        colors[i] = scan.nextInt ();
			
        code |= colors[i] << (16-(8*i));
			
    
		}
    System.out.println ("The code is " + code + ".");
		
    for(int i=0;
		i<3;
		i++)
        System.out.println ("Your "+data[i]+" value is: " + ((code & mask[i]) >> (16-(8*i))));
		

	}


}