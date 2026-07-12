public class GPTCloneBench  {

public static void main(String[] args) throws IOException, InterruptedException  {
	
    ProcessBuilder processBuilder = new ProcessBuilder(args[0]);
		
    Map<String, String> environment = processBuilder.environment();
		
    final Process proc = processBuilder.start();
		
    BufferedReader print = new BufferedReader(new InputStreamReader(proc.getInputStream()));
		
    String data;
		
    while ((data = print.readLine()) != null) System.out.println(data);
		
    System.out.println("Program terminated!");
		

	}


}