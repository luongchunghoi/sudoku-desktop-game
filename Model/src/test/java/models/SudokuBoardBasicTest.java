package models;

import org.junit.jupiter.api.Test;
import sudoku.model.exceptions.FillingBoardSudokuException;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

import static org.junit.jupiter.api.Assertions.*;

public class SudokuBoardBasicTest {

    @Test
    public void testBoardSizeIsNine() {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        assertEquals(9, board.getSize());
    }

    @Test
    public void testNewBoardHasAllZeros() {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                assertEquals(0, board.getField(x, y).getValue());
            }
        }
    }

    @Test
    public void testSolvedBoardIsValid() throws FillingBoardSudokuException {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();
        assertTrue(board.isValidSudoku());
    }
}