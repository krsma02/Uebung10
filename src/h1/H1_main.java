package h1;

public class H1_main {

	public static void main(String[] args) {
		Cell[] startCells = {
	            new Cell(0, 4),
	            new Cell(1, 1),
	            new Cell(2, 2),
	            new Cell(2, 3),
	            new Cell(3, 1),
	            new Cell(3, 2)
	        };

	        Grid grid = new Grid(startCells, 4, 5);

	        System.out.println("Generation 0:");
	        printGrid(grid);

	        grid.computeGeneration(1);
	        System.out.println("\nGeneration 1:");
	        printGrid(grid);

	        grid.computeGeneration(1);
	        System.out.println("\nGeneration 2:");
	        printGrid(grid);
	    }

	    private static void printGrid(Grid grid) {
	        Cell[][] arr = grid.getGridArray();

	        for (int i = 0; i < arr.length; i++) {
	            for (int j = 0; j < arr[0].length; j++) {
	                System.out.print(arr[i][j].isAlive() ? "1 " : "0 ");
	            }
	            System.out.println();
	        }
	    }
}
