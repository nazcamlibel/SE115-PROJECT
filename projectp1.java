//SE115 PROJECT PART 1-LOAD DATA-
import java.io.*;
import java.util.*;
public class projectp1 {
    static final int MONTHS = 12;
    static final int DAYS = 28;
    static final int COMMS = 5;
    static String[] commodities = {"Gold", "Oil", "Silver", "Wheat", "Copper"};
    static String[] months = {"January","February","March","April","May","June",
            "July","August","September","October","November","December"};


    // ======== REQUIRED METHOD LOAD DATA (Students fill this) ========
    static int[][][] profit = new int[MONTHS][DAYS][COMMS];

    public static void loadData() {
        for (int m = 0; m < MONTHS; m++) {
            String fileName = "Data_Files/" + months[m] + ".txt";
            Scanner sc = null;
            try {
                sc = new Scanner(new File(fileName));
                while (sc.hasNextLine()) {
                    String line = sc.nextLine();
                    String[] parts = line.split(",");
                    if (parts.length != 3) continue;
                    int day;
                    int profitValue;
                    try {
                        day = Integer.parseInt(parts[0].trim());
                        profitValue = Integer.parseInt(parts[2].trim());
                    } catch (Exception e) {
                        continue;
                    }
                    if (day < 1 || day > 28) continue;
                    String comm = parts[1].trim();
                    int cIndex = -1;
                    for (int i = 0; i < COMMS; i++) {
                        if (commodities[i].equals(comm)) {
                            cIndex = i;
                            break;
                        }
                    }
                    if (cIndex == -1) continue;
                    profit[m][day - 1][cIndex] = profitValue;
                }
            } catch (Exception e) {
            } finally {
                if (sc != null) {
                    sc.close();
                }
            }
        }
    }
}
