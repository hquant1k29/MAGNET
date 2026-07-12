public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    FileInputStream finput = new FileInputStream ("D:\\Test.txt");
		
    BufferedReader reader = new BufferedReader (new InputStreamReader (finput));
		
    String str;
		
    int xSum = 0;
		
    int ySum = 0;
		
    while ((str = reader.readLine ()) != null)  {
		
        if (str.contains ("x="))  {
			
            xSum += Integer.parseInt (str.split ("=") [1].trim ());
				
        
			}
        if (str.contains ("y="))  {
			
            ySum += Integer.parseInt (str.split ("=") [1].trim ());
				
        
			}
    
		}
    System.out.println ("Sum x is: " + xSum + " Sum y is: " + ySum);
		

	}


}