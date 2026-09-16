package org.granitesecurity.greetings.research.capitol3;

public class BinarySequiences {
    static int[] binary;
    static int ones = 0;

    static void main() {
        System.out.println("OK");
        String n = IO.readln("Read n: ");
        String m = IO.readln("Read m: ");
        genBinarySequences(Integer.parseInt(n), Integer.parseInt(m));

    }

    static void genBinarySequences(int n, int m) {
        binary = new int[n];
        genBinarySequencesR(n,m,0);

    }

    static void genBinarySequencesR(int n, int m, int k) {
        if (k == n) {
            if (m == ones) {
                display();
            }
            return;
        }
        for (int i = 1; i < 3; i++) {
            binary[k]=i; ones++;
            if(ones == m)
            genBinarySequencesR(n,m,k+1);
            binary[k]=0; ones--;
        }
//        binary[k]=0; ones--;
        genBinarySequencesR(n,m,k+1);

    }

    private static void display() {
        //print the array binary
        for (int i = 0; i < binary.length-1; i++) {
            System.out.print(binary[i]+", ");
        }
        System.out.print(binary[binary.length-1]);
        System.out.println();
    }
}
