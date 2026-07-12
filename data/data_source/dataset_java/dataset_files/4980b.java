public class GPTCloneBench  {

private void transform (XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, XSSFCell cellOld, HSSFCell cellNew)  {
	
    cellNew.setCellComment (cellOld.getCellComment ());
		
    Integer hash = cellOld.getCellStyle ().hashCode ();
		
    if (this.styleMap != null && ! this.styleMap.containsKey (hash))  {
		
        this.transform (workbookOld, workbookNew, hash, cellOld.getCellStyle (), (HSSFCellStyle) workbookNew.createCellStyle ());
			
    
		}
    cellNew.setCellStyle (this.styleMap.get (hash));
		
    switch (cellOld.getCellType ())  {
		
        case Cell.CELL_TYPE_BLANK :
            break;
			
        case Cell.CELL_TYPE_BOOLEAN :
            setBooleanValue (cellOld, cellNew);
			
            break;
			
        case Cell.CELL_TYPE_ERROR :
            setErrorValue (cellOld, cellNew);
			
            break;
			
        case Cell.CELL_TYPE_FORMULA :
            setFormulaValue (cellOld, cellNew);
			
            break;
			
        case Cell.CELL_TYPE_NUMERIC :
            setNumericValue (cellOld, cellNew);
			
            break;
			
        case Cell.CELL_TYPE_STRING :
            setStringValue (cellOld, cellNew);
			
            break;
			
        default :
            System.out.println ("transform: Unbekannter Zellentyp " + cellOld.getCellType ());
			
    
		}

	}


}