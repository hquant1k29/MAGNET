public class GPTCloneBench  {

 @Override
protected void paintComponent(Graphics g)  {
	
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setColor(Color.magenta);
		
    g2.fillRect(100, 100, 200, 200);
		
    g2.clearRect(0, 0, 50, 50);
		
    g2.dispose();
		

	}


}