package no.hvl.dat100.tabeller;

public class Tabeller {

	// a)
	public static void skrivUt(int[] tabell) {
        for  (int i : tabell) {
            System.out.println(i);
        }
	}

	// b)
	public static String tilStreng(int[] tabell) {
       String word = "[";
        for (int i = 0; i < tabell.length; i++) {
            word += tabell[i];
            if (i <tabell.length-1) {
                word+=",";
            }
        }
        word+= "]";
        return word;
	}

	// c)
	public static int summer(int[] tabell) {
        int summ = 0;
        for (int i = 0; i < tabell.length; i++) {
            summ += tabell[i];
        }
        return summ;
    }

	// d)
	public static boolean finnesTall(int[] tabell, int tall) {
        for (int i = 0; i < tabell.length; i++) {
            if (tabell[i] == tall) {
                return true;
            }

        }
        return false;
    }

	// e)
	public static int posisjonTall(int[] tabell, int tall) {
        for (int i = 0; i < tabell.length; i++) {
            if (tabell[i] == tall) {
                return i;
            }
        }
		return -1;
	}

	// f)
	public static int[] reverser(int[] tabell) {
        int [] reverser = new int[tabell.length];
        for (int i = 0; i < tabell.length; i++) {
            reverser[i] = tabell[tabell.length - i - 1];
        }
		return  reverser;
	}

	// g)
	public static boolean erSortert(int[] tabell) {
        boolean answer = true;
        for (int i = 0; i < tabell.length -1; i++) {
            if (tabell[i] <= tabell[i+1]) {
                answer  = true;
            }  else {
                answer = false;
                break;
            }

        }
	    return answer;
    }

	// h)
	public static int[] settSammen(int[] tabell1, int[] tabell2) {
        int [] sammensetning =  new int[tabell1.length +  tabell2.length];
        for (int i = 0; i < tabell1.length; i++) {
            sammensetning[i] = tabell1[i];
        }  for (int i = 0; i < tabell2.length; i++) {
            sammensetning[i+tabell1.length] = tabell2[i];
        }
        return sammensetning;
    }
}

