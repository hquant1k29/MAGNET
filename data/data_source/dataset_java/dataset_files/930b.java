public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.print("Enter the minimum range: ");
		
    min = sc.nextInt();
		
    System.out.print("Enter the maximum range: ");
		
    max = sc.nextInt();
		
    int num = ran.nextInt(max-min + 1) + min;
		
    System.out.println("Random Number between given range is " + num);
		

	}


}