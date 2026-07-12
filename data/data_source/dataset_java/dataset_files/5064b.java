public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List < Object > lc = Arrays.asList (new Object []  {
		true, false, 0.0, 1.0
		});
		
    List < String > lC = Arrays.asList (new String []  {
		"a", "b", "c"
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