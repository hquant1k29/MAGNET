public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String startToken = "Hello";
		
    String endToken = "Bye";
		
    boolean output = false;
		
    try (BufferedReader br = new BufferedReader(new FileReader("hello.txt")))  {
		
        String line;
			
        while ((line = br.readLine()) != null)  {
			
            if (!output && line.contains(startToken))  {
				
                output = true;
					
                line = line.substring(line.indexOf(startToken) + startToken.length());
					
            
				}
            if (output && line.contains(endToken))  {
				
                output = false;
					
                System.out.println(line.substring(0, line.indexOf(endToken)));
					
            
				}
            if (output)  {
				
                System.out.println(line);
					
            
				}
        
			}
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}