public class GPTCloneBench  {

 public void mouseDragged (MouseEvent e)  {
	
    JViewport vp = (JViewport) e.getSource();
		
    JComponent comp = (JComponent) vp.getView();
		
    Point mouseCoordinate = e.getPoint();
		
    Point viewPosition = vp.getViewPosition();
		
    int diffX = mouseCoordinate.x - pp.x;
		
    int diffY = mouseCoordinate.y - pp.y;
		
    viewPosition.setLocation(diffX, diffY);
		
    comp.scrollRectToVisible(new Rectangle(viewPosition, vp.getSize()));
		
    pp.setLocation(mouseCoordinate);
		

	}


}