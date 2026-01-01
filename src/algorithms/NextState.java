package algorithms;

import java.util.ArrayList;

public class NextState {

    int numOfRow;
    int numOfColumn;
    String[][] array;
    int iIndex, jIndex;
    boolean[][] isvisited;

    public static class State {

        public String[][] board;
        public boolean[][] isVisited;
        public int i, j;
        public State parent;
        public String move;
        public int cost;

        public State(String[][] board, boolean[][] isVisited,
            int i, int j, State parent, String move) {
            this.board = board;
            this.isVisited = isVisited;
            this.i = i;
            this.j = j;
            this.parent = parent;
            this.move = move;
            this.cost=0;
        }
    }

    ArrayList<State> list = new ArrayList<>();

    public NextState(String[][] array, boolean[][] isvisited, int numOfRow, int numOfColumn, int iIndex, int jIndex) {
        this.array = array;
        this.numOfRow = numOfRow;
        this.numOfColumn = numOfColumn;
        this.iIndex = iIndex;
        this.jIndex = jIndex;
        this.isvisited = isvisited;
    }

    public void getNextState(State current) {

        int[][] moves = {
            {-1, 0}, // Top
            {1, 0}, // Down
            {0, 1}, // Right
            {0, -1} // Left
        };

        String[] moveNames = {"Top", "Down", "Right", "Left"};

        String prevColor = current.board[current.i][current.j];

        for (int m = 0; m < moves.length; m++) {

            int newI = current.i + moves[m][0];
            int newJ = current.j + moves[m][1];

            if (newI < 0 || newI >= numOfRow || newJ < 0 || newJ >= numOfColumn) {
                continue;
            }

            if (current.board[newI][newJ].equals("X")) {
                continue;
            }

            // نسخ المصفوفة
            String[][] newArray = new String[numOfRow][numOfColumn];
            for (int r = 0; r < numOfRow; r++) {
                for (int c = 0; c < numOfColumn; c++) {
                    newArray[r][c] = current.board[r][c];
                }
            }
            boolean[][] newVisited = new boolean[numOfRow][numOfColumn];
            for (int r = 0; r < numOfRow; r++) {
                for (int c = 0; c < numOfColumn; c++) {
                    newVisited[r][c] = current.isVisited[r][c];
                }
            }
            
            String newCellColor = newArray[newI][newJ];

            if (newCellColor.equals("white")) {

                newArray[newI][newJ] = prevColor;
                newVisited[newI][newJ] = true;

            } else if (newCellColor.equals("X")) {

                break; // ممنوع الحركة

            } else if (!newVisited[newI][newJ]) {

                newVisited[newI][newJ] = true;

            } else {

                newArray[newI][newJ] = prevColor;
            }

            list.add(new State(newArray, newVisited, newI, newJ, current, moveNames[m]));
        }
    }

}
