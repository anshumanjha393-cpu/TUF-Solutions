# [144. Implement Stack using Arrays](https://takeuforward.org/practice/dsa/implement-stack-using-arrays)

![Difficulty: Unspecified](https://img.shields.io/badge/Difficulty-Unspecified-6b7280?style=for-the-badge)

---

## 📝 Problem Statement

Implement an array-backed ArrayStack. push(x) adds x to the top; pop() removes and returns the top element; top() returns it without removing it; isEmpty() returns whether the stack is empty.

The operations array starts with ArrayStack. The compact nums array contains one single-element row per push, in push order. Other operations consume no argument. Every pop and top is called on a nonempty stack.

Examples and the quiz show one result per operation: null for construction and push, and true or false for isEmpty. The judge prints only the results of pop, top, and isEmpty, in order, using 1 for true and 0 for false.

### Example 1:

Input: operations = ["ArrayStack", "push", "push", "top", "pop", "isEmpty"]

nums = [[5], [10]]

Output: [null, null, null, 10, 10, false]

Explanation:

ArrayStack stack = new ArrayStack();

stack.push(5);

stack.push(10);

stack.top(); // returns 10

stack.pop(); // returns 10

stack.isEmpty(); // returns false

### Example 2:

Input: operations = ["ArrayStack","isEmpty", "push", "pop", "isEmpty"]

nums = [[1]]

Output: [null, true, null, 1, true]

Explanation:&nbsp;

ArrayStack stack = new ArrayStack();

stack.isEmpty(); // returns true

stack.push(1);

stack.pop(); // returns 1

stack.isEmpty(); // returns true

Still unsure what the problem is asking ?

Let’s go through a few more examples, step by step, to make it clearer.

### Constraints

- 1 <= number of method calls (excluding construction) <= 100
- 1 <= x <= 100

---

## 💡 Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N)$
- **Space Complexity:** $\mathcal{O}(1)$

---

<p align="center">
  Generated with ❤️ by <a href="https://github.com/Arora-Sir">Mohit Arora</a> &nbsp;|&nbsp; Practice on <a href="https://takeuforward.org/pricing?affiliate=arorasir">TakeUForward (TUF+)</a> &nbsp;|&nbsp; ⭐ <a href="https://github.com/Arora-Sir/TUFHub">Star TUFHub on GitHub</a>
</p>
