public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scanner = new Scanner (System.in);
		
    String line = scanner.nextLine ();
		
    int trys = Integer.parseInt (line.trim ());
		
    for (int j = 0;
		
    j < trys;
		 j ++)  {
		
        double probability = processTry (scanner);
			
        System.out.println (probability);
			
    
		}
    scanner.close ();
		

	}


}