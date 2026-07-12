public class GPTCloneBench  {

public static void main(String[] args)  {
	
    CyclicBarrier cyclicBarrier = new CyclicBarrier(3);
		
    new Thread(new Tic(cyclicBarrier)).start();
		
    new Thread(new Tac(cyclicBarrier)).start();
		
    new Thread(new Toe(cyclicBarrier)).start();
		

	}


}