public class GPTCloneBench  {

 private void transform (XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, XSSFCell cellOld, HSSFCell cellNew)  {
	
    //set old cell comment to new cell comment
    cellNew.setCellComment (cellOld.getCellComment ());
		
    //hash the old cell style
    Integer hash = cellOld.getCellStyle ().hashCode ();
		
    //check if styleMap already contains the hash
    if (this.styleMap != null && ! this.styleMap.containsKey (hash))  {
		
        //transform the old cell style to a new cell style
        this.transform (workbookOld, workbookNew, hash, cellOld.getCellStyle (), (HSSFCellStyle) workbookNew.createCellStyle ());
			
    
		}
    //set the new cell style
    cellNew.setCellStyle (this.styleMap.get (hash));
		
    //get the type of cell
    switch (cellOld.getCellType ())  {
		
        //if cell is blank
        case Cell.CELL_TYPE_BLANK :
            break;
			
        //if cell is boolean
        case Cell.CELL_TYPE_BOOLEAN :
            //set the new cell value to the old cell's boolean value
            cellNew.setCellValue (cellOld.getBooleanCellValue ());
			
            break;
			
        //if cell is an error
        case Cell.CELL_TYPE_ERROR :
            //set the new cell value to the old cell's error value
            cellNew.setCellValue (cellOld.getErrorCellValue ());
			
            break;
			
        //if cell is a formula
        case Cell.CELL_TYPE_FORMULA :
            //set the new cell value to the old cell's formula
            cellNew.setCellValue (cellOld.getCellFormula ());
			
            break;
			
        //if cell is a number
        case Cell.CELL_TYPE_NUMERIC :
            //set the new cell value to the old cell's numeric value
            cellNew.setCellValue (cellOld.getNumericCellValue ());
			
            break;
			
        //if cell is a string
        case Cell.CELL_TYPE_STRING :
            //set the new cell value to the old cell's string value
            cellNew.setCellValue (cellOld.getStringCellValue ());
			
            break;
			
        //otherwise
        default :
            //print an error message
            System.out.println ("transform: Unbekannter Zellentyp " + cellOld.getCellType ());
			
    
		}

	}


}