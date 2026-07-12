public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int [] constraints =  {
		0, 1, 2, 0
		};
    List < boolean [] > items = new ArrayList < boolean [] > ();
		
    boolean [] i1 =  {
		false, true, true, false
		};
    boolean [] i2 =  {
		false, false, false, true
		};
    boolean [] i3 =  {
		true, false, false, false
		};
    boolean [] i4 =  {
		true, false, true, true
		};
    items.add (i1);
		
    items.add (i2);
		
    items.add (i3);
		
    items.add (i4);
		
    backtrack (constraints, items);
		

	}


}