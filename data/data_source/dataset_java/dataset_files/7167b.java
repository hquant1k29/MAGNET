public class GPTCloneBench  {

 public void mouseDragged (MouseEvent e)  {
	
    JViewport viewport = (JViewport) e.getSource();
		
    JComponent component = (JComponent) viewport.getView();
		
    Point mousePosition = e.getPoint();
		
    Point viewLocation = viewport.getViewPosition();
		
    int xMovement = mousePosition.x - pp.x;
		
    int yMovement = mousePosition.y - pp.y;
		
    viewLocation.translate(xMovement, yMovement);
		
    component.scrollRectToVisible(new Rectangle(viewLocation, viewport.getSize()));
		
    pp.setLocation(mousePosition);
		

	}


}