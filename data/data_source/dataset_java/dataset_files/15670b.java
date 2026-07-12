public class GPTCloneBench  {

 Node reverseLinkedListNov(Node head)
 {
	
    if (head == null || head.next == null)
        return head;
		
 
    Node secondElem = head.next;
		
 
    // reverse the rest list and put the first element at the end
    Node rest = reverseLinkedListNov(secondElem);
		
    secondElem.next = head;
		
 
    // tricky step -- see the diagram
    head.next = null;
		
 
    // fix the head pointer
    return rest;
		

	}


}