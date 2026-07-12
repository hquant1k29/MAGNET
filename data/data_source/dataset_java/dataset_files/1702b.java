public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        List <Integer> ints = new ArrayList <> ();
		
        Scanner t = new Scanner (System.in);
		
        System.out.println ("Enter number 1");
		
        ints.add (t.nextInt ());
		
        System.out.println ("Enter number 2");
		
        ints.add (t.nextInt ());
		
        System.out.println ("Enter number 3");
		
        ints.add (t.nextInt ());
		
        System.out.println ("Enter number 4");
		
        ints.add (t.nextInt ());
		
        System.out.println ("Enter number 5");
		
        ints.add (t.nextInt ());
		
        Collections.sort (ints, Comparator.comparingInt (Math::abs));
		
        System.out.println ("The number near zero 0 is" + ints.get(0));
		

	}


}