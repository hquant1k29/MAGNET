public class GPTCloneBench  {

protected void exportDone(JComponent c, Transferable data, int action)  {
	
    if (indices == null) return;
		
    DefaultListModel model = (DefaultListModel) source.getModel();
		
    Arrays.stream(indices).filter(i -> (action == MOVE) && i >= 0).forEach(model::remove);
		
    IntStream.range(0, indices.length).filter(i -> indices[i] > addIndex).forEach(i -> indices[i] += addCount);
		
    resetIndices();
		

	}


}