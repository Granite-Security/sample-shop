package org.granitesecurity.demokot.dev

object Iaka {
    val n = 5;
    val m = 3;
    val a = IntArray(m + 1);
    val used = BooleanArray(n + 1);

    @JvmStatic
    fun main(args: Array<String>) {
        println("Iaka permutari $n luate cate $m");


        backtrack(0);
    }

    fun backtrack(k: Int) {
        if (k == m) {
            print_solution();
            return;
        }

        for (i in 1..n) {
            if (!used[i]) {
                a[k] = i; used[i] = true;
                backtrack(k + 1);
                used[i] = false;
            }
        }

    }

    private fun print_solution() {
        for (i in 0..<m) {
            print("${a[i]} ");
        }
        println();
    }
}