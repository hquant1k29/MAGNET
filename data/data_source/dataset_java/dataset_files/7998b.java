public class GPTCloneBench  {

 
public static void main (String[] args)  {
	
    if (args.length == 0)  {
		
        System.out.println ("ERROR: Please input a value of 1-5");
			
        System.exit (0);
			
    
		}
    int len = args.length;
		
    for (int i = 0;
		 i <= len;
		 i ++)  {
		
        for (int j = 0;
			 j <= i;
			 j ++) System.out.print("*");
			
        System.out.println("");
			
    
		}

	}


}