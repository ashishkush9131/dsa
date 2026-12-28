# Minimum Sum Of Four Digit Number After Splitting Digits

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Language** | java |
| **Solved On** | December 29, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/minimum-sum-of-four-digit-number-after-splitting-digits/) |
| **Runtime** | 1 ms |
| **Memory** | 42 MB |

##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: Java | Straightforward
**Author**: [@AaveshK](https://leetcode.com/AaveshK/)
**Upvotes**: 95 👍
**Link**: [View Original Post](https://leetcode.com/problems/minimum-sum-of-four-digit-number-after-splitting-digits/solutions/1746997/)

---

```
class Solution
{
    public int minimumSum(int num)
    {
        int[] dig = new int[4]; // For each digit
        int cur = 0;
        while(num > 0) // Getting each digit
        {
            dig[cur++] = num % 10;
            num /= 10;
        }
        Arrays.sort(dig); // Ascending order
        int num1 = dig[0] * 10 + dig[2]; // 1st and 3rd digit
        int num2 = dig[1] * 10 + dig[3]; // 2nd and 4th digit
        return num1 + num2;
    }
}
```

</details>
