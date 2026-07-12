public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Input lower and upper range of random number:");
		
    min = sc.nextInt ();
		
    max = sc.nextInt ();
		
    int range = max - min + 1;
		
    int num = (int) (Math.random () * range) + min;
		
    System.out.println ("Random Number between given range is " + num);
		

	}


}