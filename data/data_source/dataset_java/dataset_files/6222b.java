public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int len = args.length;
		
    if (len == 0)  {
		
        sopl ("\n\tUsage: java echo <args:String[]>");
			
        System.exit (0);
			
    
		}
    sopl("\n\tEchoing inputs: \n");
		
    for (int i = 0;
		 i < len;
		 i++)  {
		
        sopl("\t" + args[i]);
			
    
		}
    sopl("\n\tReversing the order: \n");
		
    for (int i = len-1;
		 i >= 0;
		 i--) {
		
        sopl("\t" + args[i]);
			
    
		}
    sopl("");
		

	}


}