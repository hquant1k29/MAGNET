public class GPTCloneBench  {

public static void main(String[] arguments)  {
	
    System.out.print("Enter the String: ");
		
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
    try  {
		
        String str = reader.readLine();
			
        int[] counts = new int[256];
			
        str.chars().forEach(c -> counts[c]++);
			
        for(int i=0;
			i<256;
			i++)
            if(counts[i]>0) System.out.print((char)i);
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}