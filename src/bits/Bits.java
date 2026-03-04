package bits;

public class Bits {

    /*

    Bits 0 or 1
    1 to double like 1, 2, 4, 8, 16, 32, 64....

    Bitwise Operators:
    Operation Level:
    Bitwise operators work at the individual bit level of integers. They manipulate the binary representation of numbers.

    Operands:
    They typically operate on integer operands.

    Return Value:
    They return an integer value, which is the result of the bit-level operation.

    Bitwise AND (&): Performs a logical AND on corresponding bits of two operands.
    Bitwise OR (|): Performs a logical OR on corresponding bits of two operands.
    Bitwise XOR (^): Performs a logical XOR on corresponding bits of two operands.
    Bitwise NOT (~): Flips all bits of an operand (unary).
    Left Shift (<<): Shifts bits to the left, effectively multiplying by powers of 2.
    Right Shift (>>): Shifts bits to the right, effectively dividing by powers of 2.


    Also Note, Logical Operators:
    Operation Level:
    Logical operators work on boolean (true/false) values or expressions that can be evaluated as true or false.

    Operands:
    They operate on expressions that evaluate to a boolean value. In many languages, non-zero integer values are considered true, and zero is considered false.

    Return Value:
    They return a boolean value (true or false).

    Examples:
    Logical AND (&&): Returns true if both operands are true.
    Logical OR (||): Returns true if at least one operand is true.
    Logical NOT (!): Inverts the boolean value of an operand (unary).

     */
    public static void main(String[] args) {

        String binaryString = Integer.toBinaryString(5);
        System.out.println("binaryString = " + binaryString);

        // Bitwise AND (&): Performs a logical AND on corresponding bits of two operands.
        /*
        Returns 1 only if both bits are 1.
        Truth Table:
        A B     A & B
        0 1     0
        1 0     0
        0 0     0
        1 1     1

        eg:: 5 & 3 = 1
        bits : ...8 ,4 ,2 ,1
            5: ...0 ,1 ,0 ,1
            3: ...0 ,0 ,1 ,1
            &: ...0 ,0 ,0 ,1 if both the bits are 1 only return 1
           ans: 1
         */

        System.out.println("(5 & 3) = " + (5 & 3));
        System.out.println("(10 & 5) = " + (10 & 5));
        System.out.println("(10 & 6) = " + (10 & 6));

        // Note with use of AND we can find odd or even numbers with 1.
        System.out.println("(32 & 1) = " + ((32 & 1) == 0));
        System.out.println("(5 & 1) = " + ((9 & 1) == 0));

        // Bitwise OR (|): Performs a logical OR on corresponding bits of two operands.
        /*
        Returns 1 if at least one bit is 1.
        Truth Table:
        A B     A | B
        0 1     1
        1 0     1
        0 0     0
        1 1     1

        eg:: 5 | 3 = 1
        bits : ...8 ,4 ,2 ,1
            5: ...0 ,1 ,0 ,1
            3: ...0 ,0 ,1 ,1
            |: ...0 ,1 ,1 ,1 if at least one bit are 1 return 1
           ans: 7
         */

        System.out.println("(5 | 3) = " + (5 | 3));
        System.out.println("(10 | 5) = " + (10 | 5));
        System.out.println("(10 | 6) = " + (10 | 6));

        // Bitwise XOR (^): Performs a logical XOR on corresponding bits of two operands.
        /*
        Returns 1 only if the both bits are different.
        Truth Table:
        A B     A ^ B
        0 1     1
        1 0     1
        0 0     0
        1 1     0

        eg:: 5 ^ 3 = 1
        bits : ...8 ,4 ,2 ,1
            5: ...0 ,1 ,0 ,1
            3: ...0 ,0 ,1 ,1
            ^: ...0 ,1 ,1 ,0 if both bits are different return 1
           ans: 6
         */
        System.out.println("(5 ^ 3) = " + (5 ^ 3));
        System.out.println("(10 ^ 5) = " + (10 ^ 5));
        System.out.println("(10 ^ 6) = " + (10 ^ 6));

        // Bitwise NOT (~): Flips all bits of an operand (unary).
        /*
        inverts all bits.
        Truth Table:
        A  ~A
        0   1

        eg:: ~5
        bits : ...8 ,4 ,2 ,1
            5: ...0 ,1 ,0 ,1
            ~: ...1 ,0 ,1 ,0 inverts all bits.
           ans: -6
         */

        System.out.println("(~5) = " + (~5));

        // Left Shift (<<): Shifts bits to the left, effectively multiplying by powers of 2.
        /*
        Shift bits left, fills with 0s on the right.

        eg:: 5 << 1
        bits : ...8 ,4 ,2 ,1
            5: ...0 ,1 ,0 ,1
         << 1: ...1 ,0 ,1 ,0 Shift bits left, fills with 0s on the right.
           ans: 10
         */

        System.out.println("(5 << 1) = " + (5 << 1));

        // Note with use of left shift equal to num * 2^n.
        System.out.println("(8 << 1) = " + (8 << 1)); // equal to 8 * 2 = 16
        System.out.println("(10 << 1) = " + (10 << 1)); // 10 * 2 = 20
        System.out.println("(10 << 2) = " + (10 << 2)); // 10 * (2 * 2) = 10 * 4 = 40

        // Right Shift (>>): Shifts bits to the right, effectively dividing by powers of 2.
        /*
        Shift bits right, discards rightmost bits.

        eg:: 5 >> 1
        bits : ...8 ,4 ,2 ,1
            5: ...0 ,1 ,0 ,1
         >> 1: ...0 ,0 ,1 ,0 Shift bits right, discards rightmost bits.
           ans: 2
         */

        System.out.println("(5 >> 1) = " + (5 >> 1));

        // Note with use of right shift equal to num / 2^n.
        System.out.println("(8 >> 1) = " + (8 >> 1)); // equal to 8 / 2 = 4
        System.out.println("(10 >> 1) = " + (10 >> 1)); // 10 / 2 = 5
        System.out.println("(10 >> 2) = " + (10 >> 2)); // 10 / (2 * 2) = 10 / 4 = 2

        // Masking
        // Set A bit at position at 1
        int num = 5;
        int pos = 1;
        int mask = 1 << pos; // 1 left shift with position

        // 4 , 3, 2, 1, 0
        // 16, 8, 4, 2, 1
        System.out.println("(num | mask) = " + (num | mask)); // 7 because in 1 st position we added 1

        // Get A bit at position at 2
        pos = 2;
        mask = 1 << pos;

        System.out.println("(num & mask) = " + ((num & mask) >> pos));

        // Clear A bit at position at 5
        mask = ~(1 << pos);
        System.out.println("(num & mask) = " + (num & mask));
    }
}
