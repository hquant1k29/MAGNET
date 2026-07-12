public class Main  {
 
    public static void main(String[] args)  {
	 
        Random ran = new Random();
		
        System.out.println("Enter min and max range:");
		
        Scanner sc = new Scanner(System.in);
		
        int min = sc.nextInt();
		 
        int max = sc.nextInt();
		 
        System.out.println("Random Number: " + (ran.nextInt(max-min+1) + min));
		
    
	} 

}
