public class GPTCloneBench  {

 public static void main(String[] args) throws IOException, InterruptedException  {
	
    List<String> command = new ArrayList<>();
		
    command.add(args[0]);
		    ProcessBuilder builder = new ProcessBuilder(command);
		
    Map<String, String> env = builder.environment();
		
    Process proc = builder.start();
		    Reader r = new InputStreamReader(proc.getInputStream());
		
    try (BufferedReader br = new BufferedReader(r))  {
		
        String line;
			
        while ((line = br.readLine()) != null)  {
			
            System.out.println(line);
				
        
			}
    
		}
    System.out.println("Program terminated!");
		

	}


}