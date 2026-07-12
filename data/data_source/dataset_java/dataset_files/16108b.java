public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    int [] values = new int[3];
		
    int code = 0, rMask = 0xFF0000, gMask = 0xFF00, bMask = 0xFF;
		
    for (int i = 0;
		 i < 3;
		 i++)  {
		
        System.out.println ("Please enter the "+(i==0?"red":i==1?"green":"blue")+" color. Range [0, 255] only please.");
			
        values[i] = scan.nextInt ();
			
        code += (int) (values[i] * Math.pow (2, 16-(8*i)));
			
    
		}
    System.out.println ("The code is " + code + ".");
		
    System.out.println ("Your red value is: " + (code & rMask)>>16);
		
    System.out.println ("Your green value is: " + (code & gMask)>>8);
		
    System.out.println ("Your blue value is: " + (code & bMask));
		

	}


}