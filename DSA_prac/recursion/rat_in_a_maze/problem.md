# Rat in a Maze

Practice variant: Find all paths from the top-left to bottom-right of a square grid. Move up, down, left or right through open cells (1), avoiding walls (0) and repeated cells on a path. Return direction strings.

## Example

```text
[[1, 0], [1, 1]] → ["DR"]
```

<details>
<summary>Hint</summary>

Which cells should become available again when you return from a recursive call?

</details>

<details>
<summary>Approach</summary>

Mark the current cell, explore each available neighbor and undo the mark on return. Record the direction string whenever you reach the destination.

</details>

<details>
<summary>Saved code</summary>

[Java draft](./RatInAMaze.java)

The Java draft has an incomplete declaration. The original file did not specify the maze rules.

</details>
