public class GPTCloneBench  {

 public static void main (final String [] args)  {
	
    final Reader reader = new InputStreamReader(System.in);
		
    final SortNames sortNames = new SortNames (reader);
		
    sortNames.run ();
		

	}


}