public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    styleNew.setAlignment (styleOld.getAlignment ());
		
    styleNew.setBorderBottom (styleOld.getBorderBottom ());
		
    styleNew.setBorderLeft (styleOld.getBorderLeft ());
		
    styleNew.setDataFormat (this.transform (workbookOld, workbookNew, styleOld.getDataFormat ()));
		
    styleNew.setFillBackgroundColor (styleOld.getFillBackgroundColor ());
		
    styleNew.setFont (this.transform (workbookNew, styleOld.getFont (workbookOld)));
		
    styleNew.setHidden (styleOld.getHidden ());
		
    styleNew.setWrapText (styleOld.getWrapText ());
		
    this.styleMap.put (hash, styleNew);
		

	}


}