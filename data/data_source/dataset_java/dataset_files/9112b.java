public class GPTCloneBench  {

public static void main(String[] args) throws InterruptedException  {
	
    Phaser phaser = new Phaser (4);
		
    Vector<String> vector = new Vector<String>();
		
    ThreadLocalRandom tlr = ThreadLocalRandom.current();
		
    ExecutorService es = Executors.newWorkStealingPool();
		
    for (int i = 0;
		 i < 100;
		 i++)  {
		
      es.execute(new PhaserTask(phaser, vector, tlr));
			
    
		}
    es.shutdown();
		
    es.awaitTermination(1, TimeUnit.MINUTES);
		
    System.out.println(vector.size());
		

	}


}