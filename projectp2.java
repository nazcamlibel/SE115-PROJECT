//SE115 PROJECT PART 2-LOAD DATA AND FIRST THREE METHOD
import java.io.File;
import java.util.Scanner;

public class projectp2 {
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
    // ======== 10 REQUIRED METHODS (Students fill these) ========

    public static String mostProfitableCommodityInMonth(int month) {
        int bestCommodity=0;
        int profitOfBestComm=0;
        int mostProfitForEachComm=0;
        if(month<0||month>11){
            return "INVALID_MONTH";
        }else{
            for(int d=0;d<DAYS;d++){
                profitOfBestComm+=profit[month][d][0];
            }
            for(int c=1;c<COMMS;c++){
                mostProfitForEachComm=0;
                for(int d=0;d<DAYS;d++){
                    mostProfitForEachComm+= profit[month][d][c];
                }
                if(mostProfitForEachComm>profitOfBestComm){
                    profitOfBestComm = mostProfitForEachComm;
                    bestCommodity=c;
                }
            }
        }
        return commodities[bestCommodity] + " " + profitOfBestComm;
    }

    public static int totalProfitOnDay(int month, int day){
        if((month<0||month>11)||(day<1||day>28)){
            return -99999;
        }else{
            int totalprofit=0;
            for(int c=0;c<COMMS;c++){
                totalprofit+=profit[month][day-1][c];
            }
            return totalprofit;
        }
    }

    public static int commodityProfitInRange(String commodity, int from, int to) {
        int cIndex=-1;
        for(int c=0;c<COMMS;c++){
            if(commodity.equals(commodities[c])){
                cIndex = c;
                break;
            }
        }if(cIndex==-1){return -99999;}
        if((from<1||to>28) || (from>to)){return -99999;}
        else{
            int totalprofit=0;
            for(int m=0;m<MONTHS;m++){
                int fromDay=from-1;
                int toDay=to-1;
                while(fromDay<=toDay){
                    totalprofit += profit[m][fromDay][cIndex];
                    fromDay++;
                }
            }
            return totalprofit;
        }
    }
}
