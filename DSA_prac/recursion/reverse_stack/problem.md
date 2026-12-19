# Reverse Stack

Reverse a stack of integers using recursion. The first value shown is the top.

## Example

```text
[4, 3, 2, 1] → [1, 2, 3, 4]
```

<details>
<summary>Hint</summary>

After reversing the rest, where should the old top go?

</details>

<details>
<summary>Approach</summary>

Pop the top, reverse the remaining stack, then insert the saved value at the bottom. The file shows both a temporary deque and recursive insertion. Both use O(n) space including the call stack.

</details>

<details>
<summary>Saved code</summary>

[Java](./ReverseStack.java)

</details>
