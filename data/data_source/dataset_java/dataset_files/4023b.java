public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        List <Integer> nums = new ArrayList <Integer> ();
		
        Scanner in = new Scanner (System.in);
		
        System.out.println ("Enter number 1");
		
        nums.add (in.nextInt ());
		
        System.out.println ("Enter number 2");
		
        nums.add (in.nextInt ());
		
        System.out.println ("Enter number 3");
		
        nums.add (in.nextInt ());
		
        System.out.println ("Enter number 4");
		
        nums.add (in.nextInt ());
		
        System.out.println ("Enter number 5");
		
        nums.add (in.nextInt ());
		
        Collections.sort (nums, Comparator.comparingInt(Math :: abs));
		
        System.out.println ("The number near zero 0 is" + nums.get (0));
		

	}


}