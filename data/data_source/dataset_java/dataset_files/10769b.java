public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "hi there, this is is message.";
		
    int count = str.split("is",-1).length-1;
		
    System.out.println(count);
		

	}


}