public class GPTCloneBench  {

public static int count8(int num)  {
	
    if(num == 0) 
       return 0;
		
    else 
       return (num % 10 == 8 ? 1 : 0) + count8(num / 10);
		

	}


}