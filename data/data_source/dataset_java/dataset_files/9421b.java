public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int [] constraints =  {
		0, 1, 0, 2
		};
    List < boolean [] > items = new ArrayList < boolean [] > ();
		
    boolean [] i1 =  {
		false, true, false, false
		};
    boolean [] i2 =  {
		false, false, true, true
		};
    boolean [] i3 =  {
		true, true, false, false
		};
    boolean [] i4 =  {
		true, false, true, false
		};
    items.add (i1);
		
    items.add (i2);
		
    items.add (i3);
		
    items.add (i4);
		
    backtrack (constraints, items);
		

	}


}