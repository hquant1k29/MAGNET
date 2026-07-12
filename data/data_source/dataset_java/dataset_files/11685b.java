public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    try (BufferedReader br = new BufferedReader(new FileReader("D:\\Test.txt")))  {
		
        String str;
			
        int xSum = 0, ySum = 0;
			
        while ((str = br.readLine ()) != null)  {
			
            if (str.contains ("x="))
                xSum += Integer.parseInt (str.split ("=")[1].trim());
				
            if (str.contains ("y="))
                ySum += Integer.parseInt (str.split ("=")[1].trim());
				
        
			}
        System.out.println("Sum x is: " + xSum + " Sum y is: " + ySum);
			
    
		}

	}


}