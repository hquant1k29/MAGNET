public class GPTCloneBench  {

public static void main(String[] args) throws IOException, InterruptedException  {
	
    List<String> launchedCommand = Collections.singletonList(args[0]);
		
    ProcessBuilder builder = new ProcessBuilder(launchedCommand);
		
    Map<String, String> envVars = builder.environment();
		
    final Process process = builder.start();
		
    String line;
		
    try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream())))  {
		
        while ((line = reader.readLine()) != null) System.out.println(line);
			
    
		}
    System.out.println("Program terminated!");
		

	}


}