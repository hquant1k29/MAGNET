public class GPTCloneBench  {

 public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        Scanner scanner = new Scanner(inputStream);
		
        StringBuilder result = new StringBuilder();
		
        while (scanner.hasNext())  {
		
            result.append(scanner.next());
			
        
		}
        return result.toString();
		

	}


}