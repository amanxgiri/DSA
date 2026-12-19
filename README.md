# DSA practice

- **DSA_prac/** groups problems by topic, optional subtopic and problem name. Each folder holds a shared `problem.md` and the solutions written so far.
- **java_lang/** and **python_lang/** are for syntax, standard libraries and language experiments.

## Practice

Open a problem's `problem.md` in VS Code and press `Ctrl+Shift+V` to preview it. Expand the hint, approach or saved code when ready.

## New solution layout

### Java · `ProblemName.java`

```java
public class ProblemName {
    static class TreeNode {} // Optional

    static class RecursiveSolution {} // Optional

    static class Solution {
        public void algorithm() {
            helper();
        }

        private void helper() {}
    }

    public static void main(String[] args) {
        new Solution().algorithm();
    }
}
```

### Python · `problem_name.py`

```python
class TreeNode:  # Optional
    pass


class RecursiveSolution:  # Optional
    pass


class Solution:
    def algorithm(self):
        self._helper()

    def _helper(self):
        pass


if __name__ == "__main__":
    Solution().algorithm()
```

### Multiple approaches · `ClimbingStairs.java`

Give each approach the same method signature, such as `int climbStairs(int n)`, so `main` can compare their results on the same inputs.

```java
public class ClimbingStairs {
    static class RecursiveSolution {
        // Count ways by trying a one-step or two-step move.
    }

    static class MemoizedSolution {
        // Cache the result for each remaining stair count.
        // Keep the recursive helper and cache here.
    }

    static class TabulationSolution {
        // Build a table of counts from the bottom up.
    }

    static class Solution {
        // Optimized approach: keep only the previous two counts.
    }

    public static void main(String[] args) {
        // Compare all four approaches. For n = 5, each should return 8.
    }
}
```
