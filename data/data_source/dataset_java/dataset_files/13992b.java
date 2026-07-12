public class GPTCloneBench  {

public static void main(String[] args) throws IOException, InterruptedException  {
	
    ProcessBuilder pb = new ProcessBuilder();
		
    pb.command(args[0]);
		
    Map<String, String> environment = pb.environment();
		
    final Process proc = pb.start();
		
    BufferedReader print = new BufferedReader(new InputStreamReader(proc.getInputStream()));
		
    String data;
		
    while ((data = print.readLine()) != null) System.out.println(data);
		
    System.out.println("Program terminated!");
		

	}


}