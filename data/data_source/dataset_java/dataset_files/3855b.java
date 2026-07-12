public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    FileReader file = new FileReader ("D:\\Test.txt");
		
    BufferedReader br = new BufferedReader (file);
		
    String str;
		
    int xAccum = 0;
		
    int yAccum = 0;
		
    while ((str = br.readLine ()) != null)  {
		
        if (str.contains ("x="))  {
			
            xAccum += Integer.parseInt (str.split ("=") [1].trim ());
				
        
			}
        if (str.contains ("y="))  {
			
            yAccum += Integer.parseInt (str.split ("=") [1].trim ());
				
        
			}
    
		}
    System.out.println ("Accumulated x is: " + xAccum + " Accumulated y is: " + yAccum);
		

	}


}