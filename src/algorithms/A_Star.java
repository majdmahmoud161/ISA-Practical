package algorithms;

import java.util.*;

public class A_Star {

    int numOfRow, numOfColumn;
    int redIWant, greenIWant, blueIWant, yellowIWant;
    boolean[][] startVisited;

    public A_Star(int row, int column, int red, int green, int blue, int yellow) {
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
                if (cell == null) {
                    continue;
                }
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
        return r == redIWant && g == greenIWant
                && b == blueIWant && y == yellowIWant;
    }

    private int heuristic(String[][] board) {
        int r = 0, g = 0, b = 0, y = 0;
        for (String[] row : board) {
            for (String cell : row) {
                if (cell == null) {
                    continue;
                }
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
        return Math.abs(redIWant - r)
                + Math.abs(greenIWant - g)
                + Math.abs(blueIWant - b)
                + Math.abs(yellowIWant - y);
    }

    public boolean solve(String[][] startArray) {
        // يخزن افضل اف موجودة
        PriorityQueue<NextState.State> open = new PriorityQueue<>(Comparator.comparingInt(s -> s.cost + heuristic(s.board)));
        // اذا وصلنا لنفس الحالة ولكن بكلفة اكبر نرميها 
        HashMap<Hash, Integer> bestCost = new HashMap<>();

        boolean[][] visitedCopy = new boolean[numOfRow][numOfColumn];
        for (int i = 0; i < numOfRow; i++) {
            visitedCopy[i] = Arrays.copyOf(startVisited[i], numOfColumn);
        }

        NextState.State start = new NextState.State(startArray, visitedCopy, 0, 0, null, "start");
        
        start.cost = 0;
        open.add(start);
        bestCost.put(new Hash(startArray, visitedCopy, 0, 0), 0);

        while (!open.isEmpty()) {

            NextState.State current = open.poll();

            if (CheckColor(current.board)) {
                System.out.println("Solution Founding (A*)");
                System.out.println("Total cost = " + current.cost);
                print(current.board);
                return true;
            }

            NextState ns = new NextState(
                    current.board,
                    current.isVisited,
                    numOfRow,
                    numOfColumn,
                    current.i,
                    current.j
            );

            ns.list.clear();
            ns.getNextState(current);

            for (NextState.State next : ns.list) {

                String cellColor = next.board[next.i][next.j];
                int stepCost = ("white".equals(cellColor) || cellColor == null) ? 1 : 2;
                int newCost = current.cost + stepCost;
               // حساب ال جي للحالة الجديدة 
                next.cost = newCost;
                
                Hash h = new Hash(next.board, next.isVisited, next.i, next.j);
                // الشرط التالي هوي منع اعادة توسيع الحالات التي تم الوصول لها سابقا بكلفة اعلى مما يضمن كفاءة الخوارزمية
                //اذا زرنا الحالة من قبل او الطريق الجديد افضل ؟ 
                if (newCost < bestCost.get(h)) {
                    //خزن الافضل 
                    bestCost.put(h, newCost);
                    //كمل البحث 
                    open.add(next);
                    System.out.println("Move: " + next.move+ "  g=" + newCost+ "  h=" + heuristic(next.board)+ " f=" + (newCost + heuristic(next.board)));
                    print(next.board);
                    System.out.println("__________________________________");
                }
            }
        }

        System.out.println("NO solution founding");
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
