public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.print("Input the lower bound of the range: ");
		
    min = sc.nextInt();
		
    System.out.print("Input the upper bound of the range: ");
		
    max = sc.nextInt();
		
    int num = ran.nextInt(max-min + 1) + min;
		
    System.out.println("A random number between the specified range is " + num);
		

	}


}