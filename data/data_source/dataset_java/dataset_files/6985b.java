public class GPTCloneBench  {

 public static void main (String [] args)  {
	
   int min, max, difference, num;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter start of range:");
		
    min = sc.nextInt ();
		
    System.out.println ("Enter end of range:");
		
    max = sc.nextInt ();
		
    difference = max - min;
		
    num = (int)(Math.random() * difference) + min;
		
    System.out.println ("Random Number between given range is " + num);
		

	}


}