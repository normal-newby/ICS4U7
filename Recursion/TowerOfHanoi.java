package Recursion;

import java.util.ArrayList;

public class TowerOfHanoi {

    public static void main(String[] args){
        move(5, 1, 3, 2);
    }

    public static void move(int towerSize, int from, int to, int unused){
        if (towerSize == 1){
            System.out.println("move from: " + from + " to: " + to);
            return;
        }
        move(towerSize-1, from, unused, to);
        System.out.println("move from: " + from + " to: " + to);
        move(towerSize-1, unused, to, from);
    }
}
