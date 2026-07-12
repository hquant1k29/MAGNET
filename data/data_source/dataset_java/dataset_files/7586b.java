public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	int x = (int) (Math.random() * getWidth());
		
	 int y = (int) (Math.random() * getHeight());
		
	int width = (int) (Math.random() * getWidth()/2);
		 
	 int height = (int) (Math.random() * getHeight()/2);
		 
	 if (x + width > getWidth())  {
		 
	     x = getWidth() - width;
			 
	 
		} 
	 if (y + height > getHeight())  {
		 
	     y = getHeight() - height;
			 
	 
		}
	 Color c = new Color((int) (Math.random() * 360), 1.0f, 1.0f);
		
	 lstShapes.add(new MyCircle(x, y, width, height, c));
		 
	 repaint();
		

	}


}