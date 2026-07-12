public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
	 int x = (int) (Math.random() * (getWidth() / 2));
		
	 int y = (int) (Math.random() * (getHeight() / 2));
		
	 int width = (int) (Math.random() * (getWidth() / 3));
		
	 int height = (int) (Math.random() * (getHeight() / 3));
		
	if (x + width > getWidth())  {
		
	    x = getWidth() - width;
			
	
		}
	 if (y + height > getHeight())  {
		
	     y = getHeight() - height;
			
	 
		}
	 Color c = new Color((int) (Math.random() * 255), 0, 0);
		
	 lstShapes.add(new MyOval(x, y, width, height, c));
		
	 repaint();
		

	}


}