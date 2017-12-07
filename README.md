# Maximum Frequency Stack in Java

Push an integer onto the stack. Pop removes one occurrence of the most frequent remaining value. When several values tie, the one with the most recent remaining push wins. Popping an empty stack throws NoSuchElementException.

A hash map tracks each value's current count. When a push raises a value's frequency to f, append it to the stack for level f. Keep its entries at lower levels: those earlier pushes determine recency when its frequency drops again. Pop takes the newest entry from the highest level and discards that level if it becomes empty.

## Example

Push 5, 7, 5, 7, 4, 5. The first pop returns 5 because it occurs three times. Now 5 and 7 each occur twice. The second pop returns 7 because its second push came after the second push of 5.

## Big O complexity

| Operation | Time |
| --- | --- |
| push | O(1) expected amortized |
| pop | O(1) expected |

Hash operations take expected constant time. Array growth during pushes is amortized. Each remaining push has one live entry across the frequency levels, so n remaining pushes require O(n + 1) logical storage. Backing arrays can retain capacity after pops.

## Run

```sh
javac FreqStack.java
java FreqStack
```

Expected output

```text
5
7
5
4
```
