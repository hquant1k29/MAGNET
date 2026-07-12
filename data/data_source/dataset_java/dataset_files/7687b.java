public class GPTCloneBench  {

public static void main(String[] args)  {
	
    DataInputStream dis = new DataInputStream(System.in);
		
    System.out.print("Enter String");
		
    try  {
		
        String s = dis.readLine();
			
        System.out.print("Enter Integer:");
			
        int i = Integer.parseInt(dis.readLine());
			
    
		} catch (Exception e)  {
		
        System.err.println("Invalid Format!");
			
    
		}

	}


}