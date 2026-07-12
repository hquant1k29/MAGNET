public class GPTCloneBench  {

private void transform (XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, XSSFCell cellOld, HSSFCell cellNew)  {
	
    cellNew.setCellComment (cellOld.getCellComment ());
		
    Integer hash = cellOld.getCellStyle ().hashCode ();
		
    if (this.styleMap != null && ! this.styleMap.containsKey (hash))  {
		
        this.transform (workbookOld, workbookNew, hash, cellOld.getCellStyle (), (HSSFCellStyle) workbookNew.createCellStyle ());
			
    
		}
    cellNew.setCellStyle (this.styleMap.get (hash));
		
    switch (cellOld.getCellTypeEnum ())  {
		
        case BLANK :
            break;
			
        case BOOLEAN :
            cellNew.setCellValue (cellOld.getBooleanCellValue ());
			
            break;
			
        case ERROR :
            cellNew.setCellValue (cellOld.getErrorCellValue ());
			
            break;
			
        case FORMULA :
            cellNew.setCellValue (cellOld.getCellFormula ());
			
            break;
			
        case NUMERIC :
            cellNew.setCellValue (cellOld.getNumericCellValue ());
			
            break;
			
        case STRING :
            cellNew.setCellValue (cellOld.getStringCellValue ());
			
            break;
			
        default :
            System.out.println ("transform: Unbekannter Zellentyp " + cellOld.getCellTypeEnum ());
			
    
		}

	}


}