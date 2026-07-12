public class GPTCloneBench  {

  
public static void main(String[] args) throws IOException, InterruptedException  {
	
    ArrayList<String> commandList = new ArrayList<>();
		
    commandList.add(args[0]);
		
    ProcessBuilder builder = new ProcessBuilder(commandList);
		
    Map<String, String> envVariables = builder.environment();
		
    final Process process = builder.start();
		
    BufferedReader outputReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
		
    String outputLine;
		
    while ((outputLine = outputReader.readLine()) != null) System.out.println(outputLine);
		
    System.out.println("Program terminated!");
		

	}


}