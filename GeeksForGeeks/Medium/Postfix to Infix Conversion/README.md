# Postfix to Infix Conversion

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/postfix-to-infix-conversion/1)

## Solved On
09 Dec 2026 at 10:40 am

<h2><a href="https://www.geeksforgeeks.org/problems/postfix-to-infix-conversion/1">Postfix to Infix Conversion</a></h2><h3>Difficulty Level: Medium</h3><hr><p dir="ltr"><span style="font-size: 18px;">Given a string <strong>s</strong> that represents the postfix form of a valid mathematical expression. Convert it to its infix form.</span></p><p dir="ltr"><span style="font-size: 18px;"><strong>Example:</strong></span></p><pre><span style="font-size: 18px;"><strong style="font-size: 18px;">Input: </strong><span style="font-size: 18px;">s = "ab*c+" 
</span><strong style="font-size: 18px;">Output: </strong><span style="font-size: 18px;">((a*b)+c)
</span><strong style="font-size: 18px;">Explanation: </strong><span style="font-size: 18px;">The postfix expression ab*c+ represents (a*b)+c. Therefore, its equivalent infix expression is ((a*b)+c).
</span></span></pre><pre><strong style="font-size: 18px;">Input: </strong><span style="font-size: 18px;">s = "</span><span style="font-size: 14pt;">abc/-"
</span><strong style="font-size: 18px;">Output: </strong><span style="font-size: 18px;">(a-(b/c))
</span><strong style="font-size: 18px;">Explanation: </strong><span style="font-size: 18px;">The postfix expression abc/- represents a-(b/c). Therefore, its equivalent infix expression is (a-(b/c)).</span></pre>