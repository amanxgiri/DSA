# Merge Sort

Sort an integer array in ascending order by splitting and merging ranges.

## Example

```text
[4, 1, 3, 2] → [1, 2, 3, 4]
```

<details>
<summary>Hint</summary>

How can you combine two sorted halves in linear time?

</details>

<details>
<summary>Approach</summary>

Split until each range has at most one element. Compare the front values of the two sorted halves, copy the smaller one into a buffer, append leftovers and copy back.

</details>

<details>
<summary>Saved code</summary>

[Java draft](./MergeSort.java)

The Java draft splits the array. The merge step and example in main are pending.

</details>
