# Print All Subarrays

For the sequence 1 through n, print every nonempty contiguous subarray on its own line, ordered by start and then end index. Concatenate the numbers on each line.

## Example

```text
n = 3 → 1, 12, 123, 2, 23, 3 (one per line)
```

<details>
<summary>Hint</summary>

Fix the starting position and vary the end.

</details>

<details>
<summary>Approach</summary>

For each start, extend the end from that start to the last index. Print each position plus one in the inclusive range. The saved example uses n = 5.

</details>

<details>
<summary>Saved code</summary>

[Java](./Subarray.java)

</details>
