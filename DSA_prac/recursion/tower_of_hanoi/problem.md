# Tower of Hanoi

Move a positive number of disks from rod 1 to rod 2 using rod 3. Move one top disk at a time and keep smaller disks above larger ones. Print each move and return the minimum move count.

## Example

```text
4 disks → 15 moves
```

<details>
<summary>Hint</summary>

Free the largest disk first.

</details>

<details>
<summary>Approach</summary>

Move the top n − 1 disks to the spare rod, move the largest to the target, then transfer the smaller disks onto it. One disk takes one move.

</details>

<details>
<summary>Saved code</summary>

[Java](./TowerOfHanoi.java)

</details>
