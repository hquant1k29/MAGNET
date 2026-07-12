public class GPTCloneBench  {

 public static void main (String args []) throws InterruptedException  {
	
    List<String> command = new ArrayList<String>();
		
    command.add(args[0]);
		
    ProcessBuilder builder = ProcessBuilder.start(command);
		
    Process process = builder.start();
		
    InputStream is = process.getInputStream();
		
    Reader reader = new InputStreamReader(is);
		
    try (BufferedReader br = new BufferedReader(reader))  {
		
        String line;
			
        while ((line = br.readLine()) != null)  {
			
            System.out.println(line);
				
        
			}
        System.out.println("Program terminated!");
			
    
		}

	}


}