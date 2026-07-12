public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [] arr = new int[5];
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        Scanner scan = new Scanner (System.in);
			
        System.out.print ("Enter number " + (i + 1) + ": ");
			
        arr[i] = scan.nextInt();
			
    
		}
    for (int i = 0;
		 i < arr.length;
		 i++) System.out.println ("Number " + (i + 1) + ": " + arr[i]);
		

	}


}