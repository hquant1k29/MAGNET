public class GPTCloneBench  {

 private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	styleNew.setArrayFormula (styleOld.getArrayFormula ());
		
styleNew.setBorderDirection (styleOld.getBorderDirection ());
		
styleNew.setDataFormat (this.transform (workbookOld, workbookNew, styleOld.getDataFormat ()));
		
styleNew.setFillBackgroundColor (styleOld.getFillBackgroundColor ());
		
styleNew.setFillForegroundColor (styleOld.getFillForegroundColor ());
		
styleNew.setFillPattern (styleOld.getFillPattern ());
		
styleNew.setFont (this.transform (workbookNew, styleOld.getFont (workbookOld)));
		
styleNew.setHidden (styleOld.getHidden ());
		
styleNew.setIndention (styleOld.getIndention ());
		
styleNew.setLocked (styleOld.getLocked ());
		
styleNew.setVerticalAlignment (styleOld.getVerticalAlignment ());
		
styleNew.setWrapText (styleOld.getWrapText ());
		
this.styleMap.put (hash, styleNew);
		

	}


}