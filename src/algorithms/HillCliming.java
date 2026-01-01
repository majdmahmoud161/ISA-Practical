package algorithms;

import java.util.*;

public class HillCliming {

    int numOfRow, numOfColumn;
    int redIWant, greenIWant, blueIWant, yellowIWant;
    boolean[][] startVisited;

    public HillCliming(int row, int column, int red, int green, int blue, int yellow) {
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
                if (cell == null) continue;
                switch (cell) {
                    case "red": r++; break;
                    case "green": g++; break;
                    case "blue": b++; break;
                    case "yellow": y++; break;
                }
            }
        }
        return r == redIWant && g == greenIWant && b == blueIWant && y == yellowIWant;
    }

    private int heuristic(String[][] board) {
        int r = 0, g = 0, b = 0, y = 0;
        for (String[] row : board) {
            for (String cell : row) {
                if (cell == null) continue;
                switch (cell) {
                    case "red": r++; break;
                    case "green": g++; break;
                    case "blue": b++; break;
                    case "yellow": y++; break;
                }
            }
        }
        return Math.abs(redIWant - r)
             + Math.abs(greenIWant - g)
             + Math.abs(blueIWant - b)
             + Math.abs(yellowIWant - y);
    }

    public boolean solve(String[][] startArray) {

        boolean[][] visitedCopy = new boolean[numOfRow][numOfColumn];
        for (int i = 0; i < numOfRow; i++) {
            visitedCopy[i] = Arrays.copyOf(startVisited[i], numOfColumn);
        }
        

        NextState.State current = new NextState.State(startArray, visitedCopy, 0, 0, null, "start");
        int currentHeuristic = heuristic(current.board);

        while (true) {
            if (CheckColor(current.board)) {
                System.out.println("Solution Found Hill Climbing");
                print(current.board);
                return true;
            }

            NextState ns = new NextState(current.board, current.isVisited, numOfRow, numOfColumn, current.i, current.j);
            ns.list.clear();
            ns.getNextState(current);

            NextState.State bestNextCell = null;
            int bestHeuristic = currentHeuristic;

            for (NextState.State next : ns.list) {
                int h = heuristic(next.board);
                if (h < bestHeuristic) { 
                    bestHeuristic = h;
                    bestNextCell = next;
                }
            }

            if (bestNextCell == null) { 
                System.out.println("no solution founding");
                return false;
            }

            
            current = bestNextCell;
            currentHeuristic = bestHeuristic;

            System.out.println("Move: " + current.move + "  Heuristic=" + currentHeuristic);
            print(current.board);
            System.out.println("______________________");
        }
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
