public class GPTCloneBench  {

 public void mouseDragged (MouseEvent e)  {
	
    JViewport view = (JViewport) e.getSource();
		
    JComponent comp = (JComponent) view.getView();
		
    Point mouseLoc = e.getPoint();
		
    Point loc = view.getViewPosition();
		
    int x = mouseLoc.x - pp.x;
		
    int y = mouseLoc.y - pp.y;
		
    loc.translate(x, y);
		
    comp.scrollRectToVisible(new Rectangle(loc, view.getSize()));
		
    pp.setLocation(mouseLoc);
		

	}


}