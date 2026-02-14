package game;

import java.util.HashMap;

import static game.StringConstants.*;

public class Matrix {
    private final char[][] grid;

    public Matrix() {
        this.grid = this.initMatrix();
    }

    public char[][] getGrid() {
        return grid;
    }

    private char[][] initMatrix() {
        return new char[][]
            {
                    {CELL, CELL, CELL},
                    {CELL, CELL, CELL},
                    {CELL, CELL, CELL},
            };
    }

    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("Grille du Morpion :").append(LINE_SEPARATOR);
        for(char[] lines: this.grid) {
            for(char cell: lines) {
                builder.append(SPACE).append(cell).append(SPACE);
            }
            builder.append(LINE_SEPARATOR);
        }
        return builder.toString();
    }

    public void placeSymbol(int row, int col, Symbol symbol) throws IllegalArgumentException {
        if(this.grid[row][col] == CELL) {
            this.grid[row][col] = symbol.toString().charAt(0);
        } else {
            throw new IllegalArgumentException("This place is already used try another one");
        }
        System.out.println(this);
    }

    public Boolean checkRow(Symbol symbol) {
        for(char[] row : this.grid) {
            int rowCount = 0;
            for(char col: row) {
                if(!charIsEqualToSymbol(col, symbol)) {
                    break;
                }
                rowCount++;
            }
            if(rowCount == 3) {
                return true;
            }
        }
        return false;
    }

    public Boolean checkCol(Symbol symbol) {
        for(int i = 0; i < this.grid.length; i++) {
            int countCol = 0;
            for(char[] row : this.grid) {
                if(!charIsEqualToSymbol(row[i], symbol)) {
                    break;
                }
                countCol++;
            }
            if(countCol == 3) {
                return true;
            }
        }
        return false;
    }

    public Boolean checkDiag(Symbol symbol) {
        char centerPoint = this.grid[1][1];
        if(!charIsEqualToSymbol(centerPoint, symbol)) {
            return false;
        }

        char leftTopCorner = this.grid[0][0];
        if(charIsEqualToSymbol(leftTopCorner, symbol)) {
            HashMap<String, Integer> oppositeLocalisation = getOppositeLocalisation(0,0);
            char oppositeTopLeftCorner = this.grid[oppositeLocalisation.get("row")][oppositeLocalisation.get("col")];

            if(charIsEqualToSymbol(oppositeTopLeftCorner, symbol)) return true;
        }

        char leftBottomCorner = this.grid[2][0];
        if(charIsEqualToSymbol(leftBottomCorner, symbol)) {
            HashMap<String, Integer> oppositeLocalisation = getOppositeLocalisation(2,0);
            char oppositeBottomLeftCorner = this.grid[oppositeLocalisation.get("row")][oppositeLocalisation.get("col")];

            return charIsEqualToSymbol(oppositeBottomLeftCorner, symbol);
        }

        return false;
    }

    public HashMap<String, Integer> getOppositeLocalisation(int row, int col) {
        HashMap<String, Integer> localisation = new HashMap<>();

        int oppositeRow = (this.grid.length - 1) - row;
        int oppositeCol = (this.grid.length - 1) - col;

        localisation.put("row", oppositeRow);
        localisation.put("col", oppositeCol);

        return localisation;
    }

    public boolean charIsEqualToSymbol(char value, Symbol symbol) {
        return value == symbol.toString().charAt(0);
    }
}
