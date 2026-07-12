public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int count = args.length;
		
    if (count == 0)  {
		
        sopl ("\n\tUsage: java echo <args:String[]>");
			
        System.exit (0);
			
    
		}
    sop ("\n\t");
		
    for (int i = 0;
		 i < count;
		 i ++)  {
		
        sop (args [i] + " ");
			
    
		}
    sop ("\n\t");
		
    for (int i = count-1;
		 i >= 0;
		 i--) sop (args [i] + " ");
		
    sopl ("");
		

	}


}