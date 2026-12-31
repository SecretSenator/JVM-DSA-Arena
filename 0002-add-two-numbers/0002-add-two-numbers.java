import java.math.BigInteger;
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        BigInteger num1 = BigInteger.ZERO;
        BigInteger num2 = BigInteger.ZERO;
        BigInteger mul = BigInteger.ONE;

        while (l1 != null) {
            num1 = num1.add(mul.multiply(BigInteger.valueOf(l1.val)));
            mul = mul.multiply(BigInteger.TEN);
            l1 = l1.next;
        }

        mul = BigInteger.ONE;
        while (l2 != null) {
            num2 = num2.add(mul.multiply(BigInteger.valueOf(l2.val)));
            mul = mul.multiply(BigInteger.TEN);
            l2 = l2.next;
        }

        BigInteger num3 = num1.add(num2);
        ListNode l3 = new ListNode(0);
        ListNode result = l3;

        while (num3.compareTo(BigInteger.ZERO) > 0) {
            int t = num3.mod(BigInteger.TEN).intValue();
            result.next = new ListNode(t);
            num3 = num3.divide(BigInteger.TEN);
            result = result.next;
        }

        if(l3.next == null)
            return l3;
        return l3.next;
    }
}