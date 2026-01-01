package algorithms;

import java.util.ArrayList;
import java.util.Scanner;

public class Algorithms {

    public static void main(String[] args) {
         Scanner in = new Scanner(System.in);
        System.out.println("enter row number : ");
        int numOfRow = in.nextInt();
        System.out.println("enter column number");
        int numOfColumn = in.nextInt();
        String[][] array = new String[numOfRow][numOfColumn];

        String[][] CopyArray = new String[numOfRow][numOfColumn];

        for (int r = 0; r < numOfRow; r++) {
            for (int c = 0; c < numOfColumn; c++) {
                CopyArray[r][c] = array[r][c];
            }
        }
        
        boolean[][] isvisited = new boolean[numOfRow][numOfColumn];
// 
//String[][] board = {
//    { "red",    "white",  "X",      "white" },
//    { "white",  "green",  "white",  "white" },
//    { "white",  "X",      "blue",   "white" },
//    { "white",  "white",  "white",  "yellow" }
//};
//
//
//



               
        String[][] arrays = {
                {"X", "X", "X","red","X","X","X"},
                {"X", "X", "X","white","X","X","X"},
                {"X", "X", "X","blue","white","white","white"},
                {"X", "X", "X","white","X","X","X"},
                {"white","white","white","green","X","X","X",},
                {"X","X","X","white","X","X","X"},
                {"X","X","X","yellow","white","white","X"},
                {"X","X","white","white","X","X","X",},
                {"X","X","red","X","X","X","X",}
        };
//        String[][]arrayss={
//            {"white","red","white"},
//            {"white","blue","yellow"},
//            {"white","green","white"}
//        };
        
        BFSSolver solver = new BFSSolver(numOfRow,numOfColumn, 3, 5, 6, 3);
        solver.solve(arrays);
        
//        UCS solver1 = new UCS(numOfRow, numOfColumn, 4, 4, 4, 4);
//        solver1.solve(arrays);
//            A_Star astar = new A_Star(numOfRow, numOfColumn, 3, 5, 6, 3);
//            astar.solve(arrays);
       
//
//        DFSSolver solver1=new DFSSolver(3, 3, 2, 2, 2, 2);
//        solver1.solve(arrays);

    }
}
