/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package algorithms;

import java.util.*;

public class DFSSolver {

    int numOfRow, numOfColumn;
    int redIWant, greenIWant, blueIWant, yellowIWant;
    boolean[][] statrtVisited;

    public DFSSolver(int r, int c, int red, int green, int blue, int yellow) {
        numOfRow = r;
        numOfColumn = c;
        redIWant = red;
        greenIWant = green;
        blueIWant = blue;
        yellowIWant = yellow;
        statrtVisited = new boolean[numOfRow][numOfColumn];
        statrtVisited[0][0] = true;
    }

    private boolean CheckColor(String[][] array) {
        int r = 0, g = 0, b = 0, y = 0;

        for (String[] row : array) {
            for (String cell : row) {
                if (cell != null) {
                    switch (cell) {
                        case "red":
                            r++;
                            break;
                        case "green":
                            g++;
                            break;
                        case "blue":
                            b++;
                            break;
                        case "yellow":
                            y++;
                            break;
                    }
                }
            }
        }

        return r == redIWant && g == greenIWant
                && b == blueIWant && y == yellowIWant;
    }

    public boolean solve(String[][] startArray) {

        Stack<NextState.State> stack = new Stack<>();
        HashSet<Hash> visited = new HashSet<>();

        NextState.State start = new NextState.State(startArray,statrtVisited, 0, 0, null, "start");
        stack.push(start);
        visited.add(new Hash(startArray,statrtVisited, 0, 0));

        while (!stack.isEmpty()) {
            NextState.State current = stack.pop();

            if (CheckColor(current.board)) {
                System.out.println("solution funding");
                print(current.board);
                return true;
            }
            NextState ns = new NextState(current.board,statrtVisited, numOfRow, numOfColumn, current.i, current.j);
            ns.getNextState(current);

            for (NextState.State next : ns.list) {
                Hash h = new Hash(next.board,statrtVisited, next.i, next.j);
                if (!visited.contains(h)) {
                    visited.add(h);

                 
                    System.out.println("Move: " + next.move);
                    print(next.board);
                    System.out.println("_____________________________________________-");

                    stack.push(next);
                }
            }
        }

        System.out.println("no solution funding");
        return false;
    }

    private void print(String[][] array) {
        for (int i = 0; i < numOfRow; i++) {
            for (int j = 0; j < numOfColumn; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }

    
}
