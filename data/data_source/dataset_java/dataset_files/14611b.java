public class GPTCloneBench  {

 public static void main (String args []) throws Exception  {
	
    Scanner cin = new Scanner(System.in);
		
    System.out.println ("enter size of the array");
		
    int l = cin.nextInt ();
		
    int [] a = new int [l];
		
    for (int i = 0;
		 i < l;
		 i++)  {
		
        System.out.println ("enter a element");
			
        int el = cin.nextInt();
			
        a [i] = el;
			
    
		}
    Arrays.sort(a);
		
    a = IntStream.of(a).distinct().toArray();
		
    for (int value : a) System.out.println(value);
		

	}


}