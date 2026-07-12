public class GPTCloneBench  {

    public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        StringBuilder result = new StringBuilder (UTF_8);
		
        Scanner sc = new Scanner (inputStream);
		
        while (sc.hasNextLine()) {
		
            if (result.length() > 0) {
			
                result.append (System.getProperty ("line.separator"));
				
            
			}
            result.append (sc.nextLine());
			
        
		}
        return result.toString();
		

	}


}