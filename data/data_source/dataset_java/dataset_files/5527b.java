public class GPTCloneBench  {

public int compare (String o1, String o2)  {
	
    System.out.println ("Compare(" + o1 + "," + o2 + ")");
		
    char [] a1 = o1.toCharArray ();
		
    char [] a2 = o2.toCharArray ();
		
    Arrays.sort (a1);
		
    Arrays.sort (a2);
		
    return a1.length - a2.length;
		

	}


}