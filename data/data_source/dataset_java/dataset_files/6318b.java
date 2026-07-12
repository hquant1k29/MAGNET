public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int len = args.length;
		
    if (len == 0)  {
		
        sopl ("\n\tUsage: java echo <args:String[]>");
			
        System.exit (0);
			
    
		}
    sopl("\n\tEchoing inputs: \n");
		
    for (int i = 0;
		 i < len-1;
		 i++) {
		
        sop(args[i] + ", ");
			
    
		}
    sopl(args[len-1]);
		
    sopl("\n\tReversing the order: \n");
		
    for (int i  = len-1;
		 i >= 1;
		 i--) {
		
        sop(args[i] + ", ");
			
    
		}
    sopl(args[0]);
		
    sopl("");
		

	}


}