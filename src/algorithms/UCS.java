package algorithms;

import java.util.*;

public class UCS {

    int numOfRow, numOfColumn;
    int redIWant, greenIWant, blueIWant, yellowIWant;
    boolean[][] startVisited;

    public UCS(int row, int column, int red, int green, int blue, int yellow) {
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
        return r == redIWant && g == greenIWant
                && b == blueIWant && y == yellowIWant;
    }

    public boolean solve(String[][] startArray) {

        // هي الطابور انتظار حسب الكلفة لازم تكون اقل شي 
        PriorityQueue<NextState.State> pq = new PriorityQueue<>(Comparator.comparingInt(s -> s.cost));

        //نسخنا مصفوفة الزيارات 
        boolean[][] startVisitedCopy = new boolean[numOfRow][numOfColumn];
        for (int i = 0; i < numOfRow; i++) {
            startVisitedCopy[i] = Arrays.copyOf(startVisited[i], numOfColumn);
        }

        //مشان خزن كل بود شو تكلفتا 
//        اجتناب زيادة الحالة نفسها اذا كانت كلفتها اكبر 
        HashMap<Hash, Integer> visitedCost = new HashMap<>();
        

        NextState.State start = new NextState.State(startArray, startVisitedCopy, 0, 0, null, "start");
        start.cost = 0;
        pq.add(start);
        visitedCost.put(new Hash(startArray, startVisitedCopy, 0, 0), 0);

        while (!pq.isEmpty()) {
            //اخراج الحالة ذات الكلفة الاقل 
            NextState.State current = pq.poll();

            
            if (CheckColor(current.board)) {
                System.out.println("Solution found");
                System.out.println("Total cost = " + current.cost);
                print(current.board);
                return true;
            }
            //توليد الحالات التالية 
            NextState ns = new NextState(current.board,current.isVisited,numOfRow,numOfColumn,current.i,current.j);

            ns.list.clear(); 
            ns.getNextState(current);

            for (NextState.State next : ns.list) {
                String cellColor = next.board[next.i][next.j];
                int stepCost = (cellColor == null || "white".equals(cellColor)) ? 1 : 2;
                int newCost = current.cost + stepCost;
                next.cost = newCost;

                
                Hash h = new Hash(next.board, next.isVisited, next.i, next.j);

                if (!visitedCost.containsKey(h) || newCost < visitedCost.get(h)) {

                    visitedCost.put(h, newCost);
                    pq.add(next);

                    System.out.println("Move: " + next.move + " | Step cost: " + stepCost + " | Total cost: " + newCost);
                    print(next.board);
                    System.out.println("____________________________________________");
                }
            }
        }

        System.out.println("NO solution found");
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
