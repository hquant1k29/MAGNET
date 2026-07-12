public class GPTCloneBench  {

public static void main (String [] args)  {
	
 if (args.length != 2)  {
		
        System.out.println ("usage: ./zipf size skew");
			
        System.exit (- 1);
			
    
		}
    ZipfGenerator zipf = new ZipfGenerator (Integer.valueOf (args [0]), Double.valueOf (args [1]));
		
    int sum = 0;
		
    for (int i = 1;
		
    i <= 1000000;
		 i ++)  {
		
        sum += zipf.next ();
			
    
		}
    for (int i = 0;
		
    i < 10;
		 i ++)  {
		
        System.out.println (i + " Average prob: " + sum/1000000.0);
			
    
		}

	}


}