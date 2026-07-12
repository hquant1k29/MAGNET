public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List < Character > lc = Arrays.asList (new Character []  {
		'A', 'B', 'C', 'D'
		});
		
    List < Number > lC = Arrays.asList (new Number []  {
		1, 2, 3
		});
		
    List < Boolean > li = Arrays.asList (new Boolean []  {
		true, false
		});
		
    List < List < Object > > llo = new ArrayList < List < Object > > ();
		
    llo.add (lc);
		
    llo.add (lC);
		
    llo.add (li);
		
    CartesianIterable < Object > ci = new CartesianIterable < Object > (llo);
		
    for (List < Object > lo : ci) show (lo);
		

	}


}