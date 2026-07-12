public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    boolean increment = direction == DOWN || direction == RIGHT;
		
    (direction == UP || direction == DOWN ? draw::incrementY : draw::incrementX).apply(increment);
		

	}


}