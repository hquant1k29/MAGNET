public class GPTCloneBench  {

public static void main (String args []) throws java.io.IOException  {
	
    List < String > list = new LinkedList < String > ();
		
    list.add ("A");
		
    list.add ("B");
		
    list.add ("A");
		
    list.add ("B");
		
    list.add ("C");
		
    list.add ("D");
		
    Collections.sort (list);
		
    List < LinkedList < String > > arrays = new LinkedList < LinkedList < String > > ();
		
    int k = 0;
		
    for (int i = 0;
		
    i < list.size ();
		)  {
		
        int count = Collections.frequency (list, list.get (i));
			
        arrays.add (new LinkedList < String > ());
			
        for (int j = 0;
			
        j < count;
			 j ++)  {
			
            arrays.get (k).add (list.get (i));
				
        
			}
        i += count;
			
        k ++;
			
    
		}
    for (LinkedList < String > arr : arrays)  {
		
        for (String s : arr)  {
			
            System.out.print (s + " ");
				
        
			}
        System.out.println ();
			
    
		}

	}


}