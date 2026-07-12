public class GPTCloneBench  {

public static void main(String[] args) throws IOException, InterruptedException  {
	
    List<String> commandList = Arrays.asList(args[0]);
		
    ProcessBuilder build = new ProcessBuilder(commandList);
		
    Map<String, String> environment = build.environment();
		
    final Process startProcess = build.start();
		
    BufferedReader print = new BufferedReader(new InputStreamReader(startProcess.getInputStream()));
		
    String data;
		
    while ((data = print.readLine()) != null) System.out.println(data);
		
    System.out.println("Program terminated!");
		

	}


}