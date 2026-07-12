public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    int code;
		
    int red, green, blue;
		
    int rMask = 0xFF0000, gMask = 0xFF00, bMask = 0xFF;
		
    System.out.println ("Please enter the red color. Range [0, 255] only please.");
		
    red = scan.nextInt ();
		
    System.out.println ("Please enter the green color. Range [0, 255] only please.");
		
    green = scan.nextInt ();
		
    System.out.println ("Please enter the blue color. Range [0, 255] only please.");
		
    blue = scan.nextInt ();
		
    code = (red << 16) & rMask + (green << 8) & gMask + (blue & bMask);
		
    System.out.println ("The code is " + code + ".");
		
    red = (code >> 16) & 0xFF;
		
    green = (code >> 8) & 0xFF;
		
    blue = code & 0xFF;
		
    System.out.println ("Your red value is: " + red);
		
    System.out.println ("Your green value is: " + green);
		
    System.out.println ("Your blue value is: " + blue);
		

	}


}