# 1480. Running Sum of 1D Array

## Difficulty

Easy

## Pattern

Prefix Sum

## Idea

Each element stores the sum of all previous elements.

runningSum[i] = runningSum[i-1] + nums[i]

## Time Complexity

O(n)

## Space Complexity

O(1)

## Learnings

- Prefix Sum basics
- In-place computation