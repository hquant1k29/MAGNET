public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Input lower bound:");
		
    min = sc.nextInt ();
		
    System.out.println ("Input upper bound:");
		
    max = sc.nextInt ();
		
    int num = ran.nextInt(max - min) + min;
		
    System.out.println ("Random Number between given range is " + num);
		

	}


}