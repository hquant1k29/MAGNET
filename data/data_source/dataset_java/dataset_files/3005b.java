public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int params = args.length;
		
    if (params == 0)  {
		
        sopl ("\n\tUsage: java echo <args:String[]>");
			
        System.exit (0);
			
    
		}
    sop ("\n\t");
		
    for (int i = 0;
		
    i < params;
		 i ++)  {
		
        sop (args [i] + " ");
			
    
		}
    sop ("\n\t");
		
    for (int i = 0;
		 i < params;
		 i++) sop (args [params - i - 1] + " ");
		
    sopl ("");
		

	}


}