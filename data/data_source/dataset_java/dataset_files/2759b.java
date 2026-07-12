public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int [] constraints =  {
		3, 0, 0, 1
		};
    List < boolean [] > items = new ArrayList < boolean [] > ();
		
    boolean [] i1 =  {
		true, false, true, true
		};
    boolean [] i2 =  {
		true, false, false, false
		};
    boolean [] i3 =  {
		false, true, false, true
		};
    boolean [] i4 =  {
		false, false, false, false
		};
    items.add (i1);
		
    items.add (i2);
		
    items.add (i3);
		
    items.add (i4);
		
    backtrack (constraints, items);
		

	}


}