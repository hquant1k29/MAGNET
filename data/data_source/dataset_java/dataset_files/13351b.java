public class GPTCloneBench  {

    public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        Scanner sc = new Scanner(inputStream);
		
        StringBuilder result = new StringBuilder (UTF_8);
		
        while(sc.hasNextLine())  {
		
            result.append(sc.nextLine());
			
            result.append(System.getProperty ("line.separator"));
			
        
		}
        return result.toString();
		

	}


}