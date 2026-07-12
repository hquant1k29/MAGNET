public class GPTCloneBench  {

 //using recursive method
public static void main (String [] args)  {
	
    int len = args.length;
		
    if (len <= 0)  {
		
        System.out.println (" ERROR: Please input a value of 1-5");
			
        System.exit (0);
			
    
		} 
    printStars(len);
		

	}


}