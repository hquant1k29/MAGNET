public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int [] constraints =  {
		2, 0, 0, 1
		};
    List < boolean [] > items = new ArrayList < boolean [] > ();
		
    boolean [] i1 =  {
		true, false, false, true
		};
    boolean [] i2 =  {
		true, false, true, false
		};
    boolean [] i3 =  {
		false, true, false, false
		};
    boolean [] i4 =  {
		false, false, false, true
		};
    items.add (i1);
		
    items.add (i2);
		
    items.add (i3);
		
    items.add (i4);
		
    backtrack (constraints, items);
		

	}


}