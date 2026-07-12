public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List < Integer > lc = Arrays.asList (new Integer []  {
		1, 2, 3, 4
		});
		
    List < Object > lC = Arrays.asList (new Object []  {
		true, false, 'a', 'b'
		});
		
    List < Long > li = Arrays.asList (new Long []  {
		1L, 2L, 3L, 4L
		});
		
    List < List < Object > > llo = new ArrayList < List < Object > > ();
		
    llo.add (lc);
		
    llo.add (lC);
		
    llo.add (li);
		
    CartesianIterable < Object > ci = new CartesianIterable < Object > (llo);
		
    for (List < Object > lo : ci) show (lo);
		

	}


}