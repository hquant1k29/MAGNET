public class GPTCloneBench  {

 public void mouseDragged (MouseEvent e)  {
	
    JViewport view = (JViewport) e.getSource();
		
    JComponent component = (JComponent) view.getView();
		
    Point mouseLoc = e.getPoint();
		
    Point location = view.getViewPosition();
		
    int xValue = mouseLoc.x - pp.x;
		
    int yValue = mouseLoc.y - pp.y;
		
    location.translate(xValue, yValue);
		
    component.scrollRectToVisible(new Rectangle(location, view.getSize()));
		
    pp.setLocation(mouseLoc);
		

	}


}