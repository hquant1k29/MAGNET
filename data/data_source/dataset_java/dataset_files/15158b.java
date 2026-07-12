public class GPTCloneBench  {

 public static void main (final String [] args)  {
	
    InputStreamReader reader = new InputStreamReader(System.in);
		
    BufferedReader br = new BufferedReader(reader);
		
    final SortNames sortNames = new SortNames (br);
		
    sortNames.run ();
		

	}


}