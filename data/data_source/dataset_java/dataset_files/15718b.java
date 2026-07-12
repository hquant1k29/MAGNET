public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    boolean isPositive = direction == DOWN || direction == RIGHT;
		
    if (direction == UP || direction == DOWN)
        draw.incrementY(isPositive);
		
    else if (direction == LEFT || direction == RIGHT)
        draw.incrementX(isPositive);
		

	}


}