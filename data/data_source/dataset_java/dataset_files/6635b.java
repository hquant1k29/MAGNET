public class GPTCloneBench  {

 private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFCell cellOld, XSSFCell cellNew)  {
	
    // Get cell comment
    cellNew.setCellComment (cellOld.getCellComment ());
		    // Transform style
    Integer hash = cellOld.getCellStyle ().hashCode ();
		
    if (! this.styleMap.containsKey (hash))  {
		
        this.transform (workbookOld, workbookNew, hash, cellOld.getCellStyle (), (XSSFCellStyle) workbookNew.createCellStyle ());
			
    
		}
    cellNew.setCellStyle (this.styleMap.get (hash));
		    // Set cell values
    switch (cellOld.getCellType ())  {
		
        case Cell.CELL_TYPE_BLANK :
            break;
			
        case Cell.CELL_TYPE_BOOLEAN :
            boolean boolVal = cellOld.getBooleanCellValue ();
			
            cellNew.setCellValue (boolVal);
			
            break;
			
        case Cell.CELL_TYPE_ERROR :
            int errVal = (int) cellOld.getErrorCellValue ();
			
            cellNew.setCellValue (errVal);
			
            break;
			
        case Cell.CELL_TYPE_FORMULA :
            String formula = cellOld.getCellFormula ();
			
            cellNew.setCellValue (formula);
			
            break;
			
        case Cell.CELL_TYPE_NUMERIC :
            double numVal = cellOld.getNumericCellValue ();
			
            cellNew.setCellValue (numVal);
			
            break;
			
        case Cell.CELL_TYPE_STRING :
            String strVal = cellOld.getStringCellValue ();
			
            cellNew.setCellValue (strVal);
			
            break;
			
        default :
            System.out.println ("transform: Unbekannter Zellentyp " + cellOld.getCellType ());
			
    
		}

	}


}