public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFCell cellOld, XSSFCell cellNew)  {
	
    cellNew.setComment (cellOld.getComment ());
		
    Integer hash = cellOld.getStyle ().hashCode ();
		
    if (this.styleMap != null && ! this.styleMap.containsKey (hash))  {
		
        this.transform (workbookOld, workbookNew, hash, cellOld.getStyle (), (XSSFCellStyle) workbookNew.createStyle ());
			
    
		}
    cellNew.setStyle (this.styleMap.get (hash));
		
    switch (cellOld.getType ())  {
		
        case Cell.TYPE_BLANK :
            break;
			
        case Cell.TYPE_BOOLEAN :
            cellNew.setValue (cellOld.getBooleanValue ());
			
            break;
			
        case Cell.TYPE_ERROR :
            cellNew.setErrorValue (cellOld.getErrorValue ());
			
            break;
			
        case Cell.TYPE_FORMULA :
            cellNew.setFormula (cellOld.getFormula ());
			
            break;
			
        case Cell.TYPE_NUMERIC :
            cellNew.setNumber (cellOld.getNumericValue ());
			
            break;
			
        case Cell.TYPE_STRING :
            cellNew.setText (cellOld.getStringValue ());
			
            break;
			
        default :
            System.out.println ("transform: Unbekannter Zellentyp " + cellOld.getType ());
			
    
		}

	}


}