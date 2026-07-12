public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        List <Integer> figure = new ArrayList <> ();
		
        Scanner v = new Scanner (System.in);
		
        System.out.println ("Enter number 1");
		
        figure.add (v.nextInt ());
		
        System.out.println ("Enter number 2");
		
        figure.add (v.nextInt ());
		
        System.out.println ("Enter number 3");
		
        figure.add (v.nextInt ());
		
        System.out.println ("Enter number 4");
		
        figure.add (v.nextInt ());
		
        System.out.println ("Enter number 5");
		
        figure.add (v.nextInt ());
		
        Collections.sort (figure, Comparator.comparingInt (Math::abs));
		
        System.out.println ("The number near zero 0 is" + figure.get(0));
		

	}


}