class LinkedList:
    
    def __init__(self):
        self.head = None
    
    def get(self, index: int) -> int:
        node = self.get_node(index)
        return node.val if node is not None else -1

    def insertHead(self, val: int) -> None:
        old_head = self.head
        self.head = Node(val, old_head)

    def insertTail(self, val: int) -> None:
        if self.head is None:
            self.head = Node(val)
            return

        node = self.head
        while node.next is not None:
            node = node.next
        node.next = Node(val)

    def remove(self, index: int) -> bool:
        if self.head is None:
            return False
        
        node = self.head

        if index == 0:
            if node.next is None:
                self.head = None
            else:
                self.head = node.next
            return True

        i = 0
        while i < index - 1:
            if node.next is None:
                return False
            node = node.next
            i += 1

        node_to_remove = node.next
        if node_to_remove is None:
            return False
        
        node.next = node_to_remove.next
        return True

    def getValues(self) -> List[int]:
        vals = []
        node = self.head
        if node is None:
            return vals
        while node is not None:
            vals.append(node.val)
            node = node.next
        return vals
    
    def get_node(self, index: int) -> Node:
        i = 0
        node = self.head
        while i < index and node is not None:
            node = node.next
            i += 1
        return node
        
class Node:

    def __init__(self, val: int, next: Node = None):
        self.val = val
        self.next = next
