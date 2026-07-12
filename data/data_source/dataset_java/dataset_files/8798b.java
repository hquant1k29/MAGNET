public class GPTCloneBench  {

public static void main(String[] args)  {
	
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.println("Enter your String");
		
    try  {
		
        String s = br.readLine();
			
        System.out.println("Enter your number");
			
        int i = Integer.parseInt(br.readLine());
			
    
		} catch (IOException | NumberFormatException e)  {
		
        System.err.println("Invalid Format!");
			
    
		}

	}


}