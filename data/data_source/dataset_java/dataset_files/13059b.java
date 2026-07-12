public class GPTCloneBench  {

    public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        StringBuilder result = new StringBuilder(UTF_8);
		
        Scanner sc = new Scanner (inputStream);
		
        while (sc.hasNextLine())  {
		
            result.append (sc.nextLine());
			
            result.append (System.getProperty ("line.separator"));
			
        
		}
        return result.toString();
		

	}


}