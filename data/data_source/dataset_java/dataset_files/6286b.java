public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max, num;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter lowerbound range:");
		
    min = sc.nextInt ();
		
    System.out.println ("Enter upperbound range:");
		
    max = sc.nextInt ();
		
    int difference = max - min;
		
    num = ran.nextInt (difference + 1) + min;
		
    System.out.println ("Random Number between given range is " + num);
		

	}


}