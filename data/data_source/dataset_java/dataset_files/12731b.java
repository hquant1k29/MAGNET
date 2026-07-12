public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    int[] increments = new int[]  {
		1, -1
		};
    if (direction == UP || direction == DOWN)
        draw.incrementY(direction == DOWN);
		
    if (direction == LEFT || direction == RIGHT)
        draw.incrementX(direction == RIGHT);
		

	}


}