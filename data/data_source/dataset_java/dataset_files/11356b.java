public class GPTCloneBench  {

  public static void main(String[] args)  {
	
    int[] constraints =  {
		1, 3, 2, 4
		};
    var items = java.util.List.of(
      new boolean[] {
		true, false, true, true
		},
      new boolean[] {
		false, true, false, true
		},
      new boolean[] {
		true, false, false, false
		},
      new boolean[] {
		false, true, true, false
		}
    );
		
    backtrack(constraints, items);
	}


}