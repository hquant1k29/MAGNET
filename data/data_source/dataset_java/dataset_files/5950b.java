public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    cellNew.setCellComment (cellOld.getCellComment ());
		
    Integer hash = cellOld.getCellStyle ().hashCode ();
		
    if (! this.styleMap.containsKey (hash))  {
		
        this.transform (hash, cellOld.getCellStyle (), this.workbookNew.createCellStyle ());
			
    
		}
    cellNew.setCellStyle (this.styleMap.get (hash));
		
    switch (cellOld.getCellType ())  {
		
        case Cell.CELL_TYPE_BLANK :
            break;
			
        case Cell.CELL_TYPE_BOOLEAN :
            cellNew.setCellValue (cellOld.getBooleanCellValue ());
			
            break;
			
        case Cell.CELL_TYPE_ERROR :
            String cellErrorValue = cellOld.getErrorCellValue ();
			
            cellNew.setCellErrorValue (cellErrorValue);
			
            break;
			
        case Cell.CELL_TYPE_FORMULA :
            String cellFormula = cellOld.getCellFormula ();
			
            cellNew.setCellFormula (cellFormula);
			
            break;
			
        case Cell.CELL_TYPE_NUMERIC :
            double numericCellValue = cellOld.getNumericCellValue ();
			
            cellNew.setCellValue (numericCellValue);
			
            break;
			
        case Cell.CELL_TYPE_STRING :
            String stringCellValue = cellOld.getStringCellValue ();
			
            cellNew.setCellValue (stringCellValue);
			
            break;
			
        default :
            System.out.println ("transform: Unbekannter Zellentyp " + cellOld.getCellType ());
			
    
		}

	}


}