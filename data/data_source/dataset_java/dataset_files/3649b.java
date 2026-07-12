public class GPTCloneBench  {

    public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        BufferedReader reader = new BufferedReader (new InputStreamReader (inputStream));
		
        StringBuilder result = new StringBuilder (UTF_8);
		
        String line;
		
        String separator = System.getProperty("line.separator");
		
        boolean flag = false;
		
        while ((line = reader.readLine ()) != null)  {
		
            result.append (flag ? separator : "").append (line);
			
            flag = !flag;
			
        
		}
        return result.toString ();
		

	}


}