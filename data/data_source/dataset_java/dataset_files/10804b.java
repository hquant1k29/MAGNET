public class GPTCloneBench  {

public static void main (String [] args)  {
	
    DoubleStream randoms = new Random().doubles(5, 10);
		
    System.out.println(randoms.findFirst().getAsDouble());
		

	}


}