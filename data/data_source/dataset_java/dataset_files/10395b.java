public class GPTCloneBench  {

 public String inputStreamToString (InputStream inputStream) throws IOException  {
	
    StringBuilder resultWindow = new StringBuilder ();
		
    BufferedReader reader = new BufferedReader (new InputStreamReader (inputStream));
		
    String nextLine;
		
    while ((nextLine = reader.readLine ()) != null)  {
		
        resultWindow.append (nextLine);
			
        resultWindow.append (System.getProperty ("line.separator"));
			
    
		}
    return resultWindow.toString ();
		

	}


}