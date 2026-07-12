public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        List <Integer> digist = new ArrayList <> ();
		
        Scanner u = new Scanner (System.in);
		
        System.out.println ("Enter number 1");
		
        digist.add (u.nextInt ());
		
        System.out.println ("Enter number 2");
		
        digist.add (u.nextInt ());
		
        System.out.println ("Enter number 3");
		
        digist.add (u.nextInt ());
		
        System.out.println ("Enter number 4");
		
        digist.add (u.nextInt ());
		
        System.out.println ("Enter number 5");
		
        digist.add (u.nextInt ());
		
        Collections.sort (digist, Comparator.comparingInt (Math::abs));
		
        System.out.println ("The number near zero 0 is" + digist.get(0));
		

	}


}