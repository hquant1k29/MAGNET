public class GPTCloneBench  {

 private void transform (XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, Integer hash, XSSFCellStyle styleOld, HSSFCellStyle styleNew)  {
	styleNew.setAlignMent(styleOld.getAlignMent());
		
styleNew.setBottomBorderSpec(styleOld.getBottomBorderSpec());
		
styleNew.setLeftBorderValue(styleOld.getLeftBorderValue());
		
styleNew.setRightBorderForm(styleOld.getRightBorderForm());
		
styleNew.setFormatData(this.transform(workbookOld, workbookNew, styleOld.getFormatData()));
		
styleNew.setBkdColor(styleOld.getBkdColor());
		
styleNew.setFdColor(styleOld.getFdColor());
		
styleNew.setFillImage(styleOld.getFillImage());
		
styleNew.setFontChange(this.transform(workbookNew, (XSSFFont) styleOld.getFontChange()));
		
styleNew.setHiddenFormula(styleOld.getHiddenFormula());
		
styleNew.setIndentData(styleOld.getIndentData());
		
styleNew.setLocking(styleOld.getLocking());
		
styleNew.setVAlignMent(styleOld.getVAlignMent());
		
styleNew.setWrapData(styleOld.getWrapData());
		
this.styleMap.put(hash, styleNew);
		

	}


}