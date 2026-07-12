public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    boolean increment = false;
		
    if (direction == DOWN || direction == RIGHT)
        increment = true;
		
    ExecutorService executor = Executors.newSingleThreadExecutor();
		
    executor.execute(() ->  {
		
        if (direction == UP || direction == DOWN)
            draw.incrementY(increment);
			
        if (direction == LEFT || direction == RIGHT)
            draw.incrementX(increment);
			
    
		});
		
    executor.shutdown();
		

	}


}