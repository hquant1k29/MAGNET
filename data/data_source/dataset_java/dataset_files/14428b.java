public class GPTCloneBench  {

public void draw(Graphics2D g)  {
	
    g.setColor(Color.GRAY);
		
    g.fill3DRect(75, 200, 100, 50, true);
		
    g.setColor(Color.BLACK);
		
    g.drawPolyline(new int[]  {
		50, 100, 150
		}, new int[]  {
		200, 250, 200
		}, 3);
		

	}


}