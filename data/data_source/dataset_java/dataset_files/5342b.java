public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    FileReader file = new FileReader ("D:\\Test.txt");
		
    BufferedReader br = new BufferedReader (file);
		
    String str;
		
    int xTotal = 0;
		
    int yTotal = 0;
		
    while ((str = br.readLine ()) != null)  {
		
        if (str.contains ("x="))  {
			
            xTotal += Integer.parseInt (str.split ("=") [1].trim ());
				
        
			}
        if (str.contains ("y="))  {
			
            yTotal += Integer.parseInt (str.split ("=") [1].trim ());
				
        
			}
    
		}
    System.out.println ("Total x is: " + xTotal + " Total y is: " + yTotal);
		

	}


}