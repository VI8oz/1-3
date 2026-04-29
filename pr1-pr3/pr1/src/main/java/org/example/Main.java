package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public int[] lst;

    public static void main(String[] args) {
        Main program = new Main();
        program.lst = new int[]{-2, 4, -5, 6, 0, -1, 8, -7, 9, 3};
        program.replace();
    }

    public int[] replace() {
        for (int i = 0; i < this.lst.length; i++) {
            if (this.lst[i] < 0) {
                this.lst[i] = 0;
            }
        }
        return this.lst;
    }
}
