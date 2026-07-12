public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "hi everyone this is is time";
		
    int count = str.split("is", -1).length - 1;
		
    System.out.println(count);
		

	}


}