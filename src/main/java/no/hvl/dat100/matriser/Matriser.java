package no.hvl.dat100.matriser;

public class Matriser {


	public static void skrivUt(int[][] matrise) {
		for (int i = 0; i < matrise.length; i++) {
            for (int j = 0; j < matrise[i].length; j++) {
                System.out.print(matrise[i][j] + " ");
            }
        }
	}

	// b)
	public static String tilStreng(int[][] matrise) {
        String word = "";
        for (int i = 0; i < matrise.length; i++) {
            for (int j = 0; j < matrise[i].length; j++) {
                word  += matrise[i][j] + " ";
            }
            word += "\n";
        }
        return word;
	}

	// c)
	public static int[][] skaler(int tall, int[][] matrise) {
		int[][] skalert  = new int[matrise.length][];
        for (int i = 0; i < matrise.length; i++) {
            skalert[i] = new int[matrise[i].length];
            for (int j = 0; j < matrise[i].length; j++) {
                skalert[i][j] = tall * matrise[i][j];
            }
        }
	    return skalert;
    }

	// d)
	public static boolean erLik(int[][] a, int[][] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if  (a[i].length != b[i].length) {
                return false;
            }
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] != b[i][j]) {
                    return false;
                }
            }
        }
		return true;
	}
	
	// e)
	public static int[][] speile(int[][] matrise) {

		// TODO

		throw new UnsupportedOperationException("Metoden speile ikke implementert");
	
	}

	// f)
	public static int[][] multipliser(int[][] a, int[][] b) {

		// TODO
		throw new UnsupportedOperationException("Metoden multipliser ikke implementert");
	
	}
}
