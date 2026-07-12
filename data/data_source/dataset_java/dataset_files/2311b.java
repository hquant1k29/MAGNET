public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List < String > lc = Arrays.asList (new String []  {
		"A", "B", "C", "D"
		});
		
    List < Short > lC = Arrays.asList (new Short []  {
		(short)1, (short)2, (short)3
		});
		
    List < Float > li = Arrays.asList (new Float []  {
		1.1f, 2.2f, 3.3f, 4.4f
		});
		
    List < List < Object > > llo = new ArrayList < List < Object > > ();
		
    llo.add (lc);
		
    llo.add (lC);
		
    llo.add (li);
		
    CartesianIterable < Object > ci = new CartesianIterable < Object > (llo);
		
    for (List < Object > lo : ci) show (lo);
		

	}


}