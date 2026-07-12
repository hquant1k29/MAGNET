public class GPTCloneBench  {

 public static void main (final String [] args)  {
	
    final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
    final SortNames sortNames = new SortNames (br);
		
    sortNames.run ();
		

	}


}