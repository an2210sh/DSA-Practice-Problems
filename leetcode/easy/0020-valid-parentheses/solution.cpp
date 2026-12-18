class Solution {
public:
    bool isValid(string s) {
        stack<char> x;
        for (char a : s) {
            if (a == '{' || a == '[' || a == '(') {
                x.push(a);
            } else {
                if (x.empty())
                    return false;
                if ((a == ')' && x.top() != '(') ||
                    (a == '}' && x.top() != '{') ||
                    (a == ']' && x.top() != '['))
                    return false;
                x.pop();
            }
        }
        return x.empty();
    }
};
