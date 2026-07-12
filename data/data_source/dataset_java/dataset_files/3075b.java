public class GPTCloneBench  {

public Component getTableCellEditorComponent (JTable table, Object value, boolean isSelected, int row, int col)  {
	
    Component comp = super.getTableCellEditorComponent (table, value, isSelected, row, col);
		
    if (value instanceof java.lang.String)  {
		
        DefaultStyledDocument sty_doc = new DefaultStyledDocument ();
			
        try  {
			
            sty_doc.insertString (0, (String) value, null);
				
        
			} catch (BadLocationException e)  {
			
            e.printStackTrace ();
				
        
			}
        JEditorPane jep_comp = new JEditorPane ();
			
        jep_comp.setEditable (false);
			
        return jep_comp;
			
    
		}
    return comp;
		

	}


}