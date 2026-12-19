# Quick Sort

Sort an integer array in ascending order in place using quick sort.

## Example

```text
[5, 2, 46, 7, 68, 34] → [2, 5, 7, 34, 46, 68]
```

<details>
<summary>Hint</summary>

Where should a pivot end up after one pass?

</details>

<details>
<summary>Approach</summary>

Use the last element as the pivot. Move each value at most equal to the pivot into a left prefix, then swap the pivot into the next position. Recurse on the two ranges excluding the pivot.

</details>

<details>
<summary>Saved code</summary>

[Java](./QuickSort.java)

</details>
