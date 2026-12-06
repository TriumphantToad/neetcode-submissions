from typing import List, Optional

class Node:

    def __init__(self, val: int, next: Optional["Node"] = None):
        self.val = val
        self.next = next

class LinkedList:
    
    def __init__(self):
        self.head = None
        self.tail = None
        self.size = 0
    
    def get(self, index: int) -> int:
        if not 0 <= index < self.size:
            return -1
        return self.get_node(index).val

    def insertHead(self, val: int) -> None:
        old_head = self.head
        self.head = Node(val, old_head)
        self.size += 1

        if self.size == 1:
            self.tail = self.head

    def insertTail(self, val: int) -> None:
        if self.size == 0:
            self.head = Node(val)
            self.tail = self.head
        else:
            self.tail.next = Node(val)
            self.tail = self.tail.next
        self.size += 1

    def remove(self, index: int) -> bool:
        if not 0 <= index < self.size:
            return False
        
        node = self.head

        if index == 0:
            if node.next is None:
                self.head = None
                self.tail = None
            else:
                self.head = node.next
            self.size -= 1
            
            return True

        node = self.get_node(index - 1)

        node_to_remove = node.next
        
        node.next = node_to_remove.next
        if node.next is None:
            # Removing the tail
            self.tail = node
        self.size -= 1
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
