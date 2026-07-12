public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    FileReader file = new FileReader ("D:\\Test.txt");
		
    BufferedReader br = new BufferedReader (file);
		
    String str;
		
    int xSum = 0;
		
    int ySum = 0;
		
    while ((str = br.readLine ()) != null)  {
		
        if (str.contains ("v="))  {
			
            xSum += Integer.parseInt (str.split ("=") [1].trim ());
				
        
			}
        if (str.contains ("w="))  {
			
            ySum += Integer.parseInt (str.split ("=") [1].trim ());
				
        
			}
    
		}
    System.out.println ("Sum v is: " + xSum + " Sum w is: " + ySum);
		

	}


}