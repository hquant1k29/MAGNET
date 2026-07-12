public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    Map<Direction, Runnable> actions = new HashMap<>();
		
    actions.put(Direction.UP, () -> draw.incrementY(false));
		
    actions.put(Direction.DOWN, () -> draw.incrementY(true));
		
    actions.put(Direction.LEFT, () -> draw.incrementX(false));
		
    actions.put(Direction.RIGHT, () -> draw.incrementX(true));
		
    actions.getOrDefault(direction, () ->  {
		
		}).run();
		

	}


}