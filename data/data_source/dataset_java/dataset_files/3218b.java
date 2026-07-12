public class GPTCloneBench  {

 public static void main (String [] args) throws IOException {
	
    InputStream is = new FileInputStream("D:\\Test.txt");
		
    BufferedReader br = new BufferedReader(new InputStreamReader(is));
		
    String line;
		
    int xSum = 0;
		
    int ySum = 0;
		
    while ((line = br.readLine()) != null) {
		
        if (line.startsWith("x=")) {
			
            xSum += Integer.parseInt(line.split("=")[1].trim());
				
        
			}
        if (line.startsWith("y=")) {
			
            ySum += Integer.parseInt(line.split("=")[1].trim());
				
        
			}
    
		}
    System.out.println("Sum x is: " + xSum + " Sum y is: " + ySum);
		

	}


}