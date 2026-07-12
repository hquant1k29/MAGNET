public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        List <Integer> list = new ArrayList <> ();
		
        Scanner sc = new Scanner (System.in);
		
        System.out.println ("Enter number 1");
		
        list.add (sc.nextInt ());
		
        System.out.println ("Enter number 2");
		
        list.add (sc.nextInt ());
		
        System.out.println ("Enter number 3");
		
        list.add (sc.nextInt ());
		
        System.out.println ("Enter number 4");
		
        list.add (sc.nextInt ());
		
        System.out.println ("Enter number 5");
		
        list.add (sc.nextInt ());
		
        Collections.sort (list, Comparator.comparingInt (Math::abs));
		
        System.out.println ("The number near zero 0 is" + list.get(0));
		

	}


}