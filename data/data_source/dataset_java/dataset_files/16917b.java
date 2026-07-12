public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    InputStream inputStream = System.in;
		
    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
		
    System.out.println("Please enter your address: ");
		
    String address = reader.readLine();
		
    System.out.println("You entered: "+ address);
		

	}


}