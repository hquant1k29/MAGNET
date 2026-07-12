public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scn = new Scanner (System.in);
		
    ArrayList < Integer > numbers = new ArrayList < > ();
		
    System.out.println ("Enter number 1");
		
    numbers.add (scn.nextInt ());
		
    System.out.println ("Enter number 2");
		
    numbers.add (scn.nextInt ());
		
    System.out.println ("Enter number 3");
		
    numbers.add (scn.nextInt ());
		
    System.out.println ("Enter number 4");
		
    numbers.add (scn.nextInt ());
		
    System.out.println ("Enter number 5");
		
    numbers.add (scn.nextInt ());
		
    Comparator <Integer> comp = new Comparator <Integer> ()  {
		
        @Override
        public int compare (Integer i1, Integer i2)  {
			
            return Math.abs (i1) - Math.abs (i2);
				
        
			}
    
		};
    Collections.sort (numbers, comp);
		
    System.out.println ("The number near zero 0 is" + numbers.get (0));
		

	}


}