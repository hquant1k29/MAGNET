public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	 
    FileReader fileRdr = new FileReader ("D:\\Test.txt");
		
    BufferedReader bufferr = new BufferedReader (fileRdr);
		
    String strn;
		
    int xTotal = 0;
		
    int yTotal = 0;
		
    while ((strn = bufferr.readLine ()) != null)  {
		
        if (strn.contains ("x="))  {
			
            xTotal += Integer.parseInt (strn.split ("=") [1].trim ());
				
        
			}
        if (strn.contains ("y="))  {
			
            yTotal += Integer.parseInt (strn.split ("=") [1].trim ());
				
        
			}
    
		}
    System.out.println ("Sum x is: " + xTotal + " Sum y is: " + yTotal);
		

	}


}