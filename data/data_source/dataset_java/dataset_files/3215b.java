public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scanner = new Scanner (System.in);
		
    String line = scanner.nextLine ();
		
    int attempts = Integer.parseInt (line.trim ());
		
    for (int i = 0;
		
    i < attempts;
		 i ++)  {
		
        double probability = processTry (scanner);
			
        System.out.println (probability);
			
    
		}
    scanner.close ();
		

	}


}