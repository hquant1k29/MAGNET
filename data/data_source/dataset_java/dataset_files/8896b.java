public class GPTCloneBench  {

 public void mouseDragged (MouseEvent e)  {
	
    JViewport viewPort = (JViewport) e.getSource();
		
    JComponent comp = (JComponent) viewPort.getView();
		
    Point mouseCoords = e.getPoint();
		
    Point currentPosition = viewPort.getViewPosition();
		
    int xDifference = mouseCoords.x - pp.x;
		
    int yDifference = mouseCoords.y - pp.y;
		
    currentPosition.translate(xDifference, yDifference);
		
    comp.scrollRectToVisible(new Rectangle(currentPosition, viewPort.getSize()));
		
    pp.setLocation(mouseCoords);
		

	}


}