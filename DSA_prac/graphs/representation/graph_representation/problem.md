# Directed Graph Representation

Build an adjacency list from directed edges [u, v]. Keep neighbors in input order and include only vertices with outgoing edges.

## Example

```text
n = 5, edges = [[0,1],[0,2],[1,3],[2,4],[3,4]] → {0:[1,2], 1:[3], 2:[4], 3:[4]}
```

<details>
<summary>Hint</summary>

Which endpoint should be the dictionary or map key?

</details>

<details>
<summary>Approach</summary>

For each edge, create a list for its source if needed and append the destination. The Python example prints each source and its neighbors.

</details>

<details>
<summary>Saved code</summary>

[Java draft](./GraphRepresentation.java) · [Python](./graph_representation.py)

The Java draft needs imports, input data and syntax fixes.

</details>
