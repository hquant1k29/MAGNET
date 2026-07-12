public class GPTCloneBench  {

 private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFCell cellOld, XSSFCell cellNew)  {
	
    XSSFCellStyle styleNew = (XSSFCellStyle) workbookNew.createCellStyle ();
		
    styleNew.cloneStyleFrom (cellOld.getCellStyle ());
		
    cellNew.setCellStyle (styleNew);
		
    cellNew.setCellComment (cellOld.getCellComment ());
		
    Integer hash = cellOld.getCellStyle ().hashCode ();
		
    if (this.styleMap != null && ! this.styleMap.containsKey (hash))  {
		
        this.transform (workbookOld, workbookNew, hash, cellOld.getCellStyle ());
			
    
		}
    cellNew.setCellStyle (this.styleMap.get (hash));
		
   
    if(cellOld.getCellType() == Cell.CELL_TYPE_BLANK)  {
		
        cellNew.setBlank();
			
    
		} else if(cellOld.getCellType() == Cell.CELL_TYPE_BOOLEAN)  {
		
        cellNew.setCellValue(cellOld.getBooleanCellValue());
			
    
		} else if(cellOld.getCellType() == Cell.CELL_TYPE_ERROR)  {
		
        cellNew.setCellValue(cellOld.getErrorCellValue());
			
    
		} else if(cellOld.getCellType() == Cell.CELL_TYPE_FORMULA)  {
		
        cellNew.setCellFormula(cellOld.getCellFormula());
			
    
		} else if(cellOld.getCellType() == Cell.CELL_TYPE_NUMERIC)  {
		
        cellNew.setCellValue(cellOld.getNumericCellValue());
			
    
		} else if(cellOld.getCellType() == Cell.CELL_TYPE_STRING)  {
		
        cellNew.setCellValue(cellOld.getRichStringCellValue().getString());
			
    
		}

	}


}