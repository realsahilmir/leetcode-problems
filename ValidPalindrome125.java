public class ValidPalindrome125 {
    //solution1 - Two Pointers(Using StringBuilder) T.C O(n) S.C O(n)
    
// class Solution {
//     public boolean isPalindrome(String s) {
//         s = s.toLowerCase();
//         StringBuilder sb = new StringBuilder();
//         for (int i = 0; i < s.length(); i++) {
//             char ch = s.charAt(i);
//             if ((ch >= 'a' && ch <= 'z') ||
//                 (ch >= '0' && ch <= '9')) {

//                 sb.append(ch);
//             }
//         }
//         int first = 0;
//         int last = sb.length() - 1;
//         while (first < last) {
//             if (sb.charAt(first) != sb.charAt(last)) {
//                 return false;
//             }

//             first++;
//             last--;
//         }
//         return true;
//     }
// }

}
