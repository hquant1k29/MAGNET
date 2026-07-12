public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        Scanner scn = new Scanner (System.in);
		
        int[] array = new int[5];
		
        System.out.println ("Enter number 1");
		
        array[0] = scn.nextInt ();
		
        System.out.println ("Enter number 2");
		
        array[1] = scn.nextInt ();
		
        System.out.println ("Enter number 3");
		
        array[2] = scn.nextInt ();
		
        System.out.println ("Enter number 4");
		
        array[3] = scn.nextInt ();
		
        System.out.println ("Enter number 5");
		
        array[4] = scn.nextInt ();
		
        Arrays.sort(array, Comparator.comparingInt(Math::abs));
		
        System.out.println("The number near zero 0 is" + array[0]);
		

	}


}