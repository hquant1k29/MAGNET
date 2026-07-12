public class Main  {
 
    public static void main(String[] args)  {
	 
        Random ran = new Random();
		
        System.out.println("Enter min then max value:");
		
        Scanner sc = new Scanner(System.in);
		
        int min, max;
		 
        min = sc.nextInt();
		 
        max = sc.nextInt();
		
        System.out.println((ran.nextInt(max-min+1) + min));
		
    
	} 

}
