# Count Hills And Valleys In An Array

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Language** | java |
| **Solved On** | December 29, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/count-hills-and-valleys-in-an-array/) |
| **Runtime** | 2 ms |
| **Memory** | 43 MB |

##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: Java, one pass, 7 lines, O(1) space
**Author**: [@climberig](https://leetcode.com/climberig/)
**Upvotes**: 63 👍
**Link**: [View Original Post](https://leetcode.com/problems/count-hills-and-valleys-in-an-array/solutions/1865693/)

---

```java
 public int countHillValley(int[] a){
        int r = 0, left = a[0];
        for(int i = 1; i < a.length - 1; i++)
            if(left < a[i] && a[i] > a[i + 1] || left > a[i] && a[i] < a[i + 1]){
                r++;
                left = a[i];
            }
        return r;
    }

</details>
