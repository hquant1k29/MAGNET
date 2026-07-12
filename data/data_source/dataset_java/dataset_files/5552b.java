public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [] constraints =  {
		2, 1, 0, 8
		}; 
    List < boolean [] > items = new ArrayList < boolean [] > ();
		
    boolean [] i1 =  {
		true, false, false, true
		};
    boolean [] i2 =  {
		false, false, true, false
		};
    boolean [] i3 =  {
		true, true, false, false
		};
    boolean [] i4 =  {
		false, true, true, false
		}; 
    items.add (i1);
		
    items.add (i2);
		
    items.add (i3);
		
    items.add (i4);
		
    backtrack (constraints, items);
		

	}


}