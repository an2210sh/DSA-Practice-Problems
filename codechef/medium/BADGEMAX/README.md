# BADGEMAX

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Anonymous Badges

There are $N$ people at a party, and person $i$ wears a badge with the integer $A_i$ written on it.
A person is  *anonymous*  if at least one other person has the same integer written on their badge.

You may change the integer on  **at most one**  person's badge to any positive integer.

What is the maximum possible number of anonymous people?

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of two lines of input. The first line of each test case contains a single integer $N$ — the number of people. The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$ — the integers written on the badges.
### Output Format

For each test case, output on a new line the maximum possible number of anonymous people.

### Constraints
- $1 \leq T \leq 100$
- $2 \leq N \leq 100$
- $1 \leq A_i \leq N$
### Sample 1:
Input
Output

```
3
5
1 1 1 2 3
4
1 2 3 4
6
4 4 5 5 5 6

```

```
5
2
6

```

### Explanation:

 **Test case 1:**  Change the $2$ to a $3$. All five people are now anonymous.

 **Test case 2:**  Change the $4$ to a $1$. The two people with $1$ on their badges are now anonymous, and it can be shown that no single change does better.

 **Test case 3:**  Change the $6$ to a $4$. All six people are now anonymous.

## Solution

**Language:** c_cpp  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-16T15:58:56.405Z  

```c_cpp
#include <iostream>
#include <vector>
#include <algorithm>

using namespace std;

void solve() {
    int N;
    if (!(cin >> N)) return;

    // Since 1 <= A_i <= N, we can use a frequency vector of size N + 1
    vector<int> freq(N + 1, 0);
    for (int i = 0; i < N; ++i) {
        int a;
        cin >> a;
        freq[a]++;
    }

    int initial_anon = 0;
    int singletons = 0;

    for (int val = 1; val <= N; ++val) {
        if (freq[val] >= 2) {
            initial_anon += freq[val];
        } else if (freq[val] == 1) {
            singletons++;
        }
    }

    // We can pair up at most 2 singletons with a single change,
    // or merge 1 singleton into an existing group of size >= 2.
    int gain = min(2, singletons);
    cout << initial_anon + gain << "\n";
}

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);

    int T;
    if (cin >> T) {
        while (T--) {
            solve();
        }
    }
    return 0;
}

```

---

[View on CodeChef](https://www.codechef.com/problems/BADGEMAX)