# Stack Basics

Push 1 through 5 in order. Display the stack from top to bottom, pop once and display the removed value and remaining stack.

## Example

```text
[5, 4, 3, 2, 1] → pop 5 → [4, 3, 2, 1]
```

<details>
<summary>Hint</summary>

Which end does push use on a Java deque?

</details>

<details>
<summary>Approach</summary>

Push onto the front of an ArrayDeque. Iterate from the front, pop the first element and iterate again.

</details>

<details>
<summary>Saved code</summary>

[Java](./StackBasics.java)

</details>
