/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package algorithms;

import java.util.*;

public class BFSSolver {

    int numOfRow, numOfColumn;
    int redIWant, greenIWant, blueIWant, yellowIWant;
    boolean[][] startVisited;

    public BFSSolver(int row, int column, int red, int green, int blue, int yellow) {
        numOfRow = row;
        numOfColumn = column;
        redIWant = red;
        greenIWant = green;
        blueIWant = blue;
        yellowIWant = yellow;
        startVisited = new boolean[numOfRow][numOfColumn];
        startVisited[0][0] = true;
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
        return r == redIWant && g == greenIWant && b == blueIWant && y == yellowIWant;
    }

    public boolean solve(String[][] startArray) {

        Queue<NextState.State> queue = new LinkedList<>();

        HashSet<Hash> visited = new HashSet<>();

        NextState.State start = new NextState.State(startArray, startVisited, 0, 0, null, "start");

        queue.add(start);

        visited.add(new Hash(startArray, startVisited, 0, 0));

        while (!queue.isEmpty()) {

            NextState.State current = queue.poll();

            if (CheckColor(current.board)) {
                System.out.println("solutions found");
                print(current.board);
                return true;
            }

            NextState ns = new NextState(current.board, current.isVisited, numOfRow, numOfColumn, current.i, current.j);

            ns.getNextState(current);

            for (NextState.State next : ns.list) {

                Hash h = new Hash(next.board, next.isVisited, next.i, next.j);

                if (!visited.contains(h)) {

                    visited.add(h);

                    queue.add(next);

                    System.out.println(" Move: " + next.move);

                    print(next.board);

                    System.out.println("____________________________________________");
                }
            }
        }

        System.out.println(" NO soulutions founding");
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
