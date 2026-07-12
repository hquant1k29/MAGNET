public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List < Byte > lc = Arrays.asList (new Byte []  {
		(byte)1, (byte)2, (byte)3, (byte)4
		});
		
    List < Character > lC = Arrays.asList (new Character []  {
		'a', 'b', 'c'
		});
		
    List < Double > li = Arrays.asList (new Double []  {
		1.2, 2.2, 3.2, 4.2
		});
		
    List < List < Object > > llo = new ArrayList < List < Object > > ();
		
    llo.add (lc);
		
    llo.add (lC);
		
    llo.add (li);
		
    CartesianIterable < Object > ci = new CartesianIterable < Object > (llo);
		
    for (List < Object > lo : ci) show (lo);
		

	}


}