public class GPTCloneBench  {

public static void main (String [] args)  {
	
   BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
   try  {
		
       String stringValue;
			
       while (true)  {
			
           System.out.println ("Enter a binary number: ");
				
           stringValue = reader.readLine();
				
           if (stringValue.equals ("-1")) break;
				
           System.out.println (Integer.parseInt (stringValue, 2));
				
       
			}
   
		} catch (IOException e)  {
		
       e.printStackTrace();
			
   
		}
   System.out.println ("All set !");
		

	}


}