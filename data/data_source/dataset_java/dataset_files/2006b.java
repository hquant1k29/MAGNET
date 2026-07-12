public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        List <Integer> nums = new ArrayList <> ();
		
        Scanner o = new Scanner (System.in);
		
        System.out.println ("Enter number 1");
		
        nums.add (o.nextInt ());
		
        System.out.println ("Enter number 2");
		
        nums.add (o.nextInt ());
		
        System.out.println ("Enter number 3");
		
        nums.add (o.nextInt ());
		
        System.out.println ("Enter number 4");
		
        nums.add (o.nextInt ());
		
        System.out.println ("Enter number 5");
		
        nums.add (o.nextInt ());
		
        Collections.sort (nums, Comparator.comparingInt (Math::abs));
		
        System.out.println ("The number near zero 0 is" + nums.get(0));
		

	}


}