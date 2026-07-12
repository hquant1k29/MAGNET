public class GPTCloneBench  {

public static void main(String[] args) throws IOException {
	
   Console console = System.console();
		
   int arr[]= new int[5];
		
   for(int i = 0;
		 i < 5;
		 i++) {
		
      System.out.print("Enter number " + (i + 1) + ": ");
			
      arr[i]= Integer.parseInt(console.readLine());
			
   
		}
   for(int i = 0;
		 i < 5;
		 i++) System.out.println("Number " + (i + 1) + ": " + arr[i]);
		

	}


}