public class GPTCloneBench  {

public void draw(Graphics2D g)  {
	
    g.setColor(Color.ORANGE);
		
    g.fillPolygon(new int[]  {
		50, 100, 150, 200
		}, new int[]  {
		200, 250, 200, 150
		}, 4);
		
    g.setColor(Color.BLACK);
		
    g.drawPolygon(new int[]  {
		50, 100, 150, 200
		}, new int[]  {
		200, 250, 200, 150
		}, 4);
		

	}


}