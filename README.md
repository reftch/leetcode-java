# leetcode-java
Leetcode java solutions

## Layout

```text
src/main/java/com/reftch/leetcode/solutions/  # solutions, one class per problem
src/main/java/com/reftch/leetcode/model/      # shared types (e.g. ListNode for linked lists)
src/test/java/com/reftch/leetcode/solutions/  # JUnit 5 + AssertJ tests
```

## Conventions

- Solutions use **instance methods** (like the LeetCode harness calls them),
  e.g. `new S0001_TwoSum().twoSum(nums, target)`.

## Naming

Java identifiers can't start with a digit, so `0001-two-sum` (as in `leetcode-go`)
becomes `S0001_TwoSum` (`-` is illegal in Java identifiers, `_` is used instead):

- Class: `S<zero-padded-number>_<Name>` (e.g. `S0001_TwoSum`)
- Test: `S<zero-padded-number>_<Name>Test` (e.g. `S0001_TwoSumTest`)
- Files sort alphabetically == numerically, so a problem is easy to find.

## Solutions

| Number | Problem | Solution class |
|--------|---------|----------------|
| 0001 | Two Sum | `S0001_TwoSum` |
| 0002 | Add Two Numbers | `S0002_TwoNumbers` |
| 0007 | Reverse Integer | `S0007_ReverseInteger` |
| 0009 | Palindrome Number | `S0009_PalindromeNumber` |
| 0014 | Longest Common Prefix | `S0014_LongestCommonPrefix` |
| 0020 | Valid Parentheses | `S0020_ValidParentheses` |
| 0021 | Merge Two Sorted Lists | `S0021_MergeTwoSortedLists` |

## Build

- Java 25, Maven (no extra plugins; Maven defaults handle compile & test)
- JUnit 5 (`junit-jupiter`) + AssertJ, test scope only

## Running

Run all solution tests
```bash
mvn test            
```
Run single solution tests
```bash
mvn test -Dtest=S0002_TwoNumbers  
```
