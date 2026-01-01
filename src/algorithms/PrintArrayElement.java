/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package algorithms;

/**
 *
 * @author ASUS
 */
public class PrintArrayElement {
    int numOfRow;
    int numOfColumn;
    String [][]array=new String[numOfRow][numOfColumn];
    
    public PrintArrayElement(String [][]array,int numOfRow,int numOfColumn){
        this.array=array;
        this.numOfRow=numOfRow;
        this.numOfColumn=numOfColumn;
    }
    public void PrintArray(){
         for (int i = 0; i < numOfRow; i++) {
                for (int j = 0; j < numOfColumn; j++) {
//                     System.out.print("array [" + i + "][" + j + "] = ");
                     System.out.print(array[i][j]);
                     System.out.print("  ");
                }
                System.out.println("\n");
    }
    
    }
}
