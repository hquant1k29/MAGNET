public class GPTCloneBench  {

private void transform(HSSFCell cellOld, XSSFCell cellNew)  {
	
    cellNew.setCellComment(cellOld.getCellComment());
		
    applyStyleToNewCell(cellOld, cellNew);
		
    assignValue(cellOld, cellNew);
		

	}


}