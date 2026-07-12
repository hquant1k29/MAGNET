public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        List <Integer> ints = new ArrayList <> ();
		
        Scanner scn = new Scanner (System.in);
		
        System.out.println ("Enter number 1");
		
        ints.add (scn.nextInt ());
		
        System.out.println ("Enter number 2");
		
        ints.add (scn.nextInt ());
		
        System.out.println ("Enter number 3");
		
        ints.add (scn.nextInt ());
		
        System.out.println ("Enter number 4");
		
        ints.add (scn.nextInt ());
		
        System.out.println ("Enter number 5");
		
        ints.add (scn.nextInt ());
		
        Collections.sort (ints, Comparator.comparingInt (Math::abs));
		
        System.out.println ("The number near zero 0 is" + ints.get(0));
		

	}


}