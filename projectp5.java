//SE115 PROJECT PART 5-LOAD DATA AND ALL TEN METHOD
import java.io.*;
import java.util.*;
public class projectp5 {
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

    public static int bestDayOfMonth(int month) {
        if(month<0||month>11){
            return -1;
        }else{
            int bestDay=1;
            int profitOfBestDay=0;
            for (int j = 0; j < COMMS; j++) {
                profitOfBestDay += profit[month][0][j];
            }
            for(int i=1;i<DAYS;i++){
                int totalProfitOfEachDay=0;
                for(int j=0;j<COMMS;j++){
                    totalProfitOfEachDay+=profit[month][i][j];
                }
                if(totalProfitOfEachDay>profitOfBestDay){
                    profitOfBestDay=totalProfitOfEachDay;
                    bestDay=i+1;
                }
            }
            return bestDay;
        }
    }
    public static String bestMonthForCommodity(String comm) {
        int cIndex=-1;
        for(int c=0;c<COMMS;c++){
            if(comm.equals(commodities[c])){
                cIndex = c;
                break;
            }
        }if(cIndex==-1){ return "INVALID_COMMODITY";}
        int bestMonthIndex=0;
        int profitOfBestMonth=0;
        for(int d=0;d<DAYS;d++){
            profitOfBestMonth+=profit[0][d][cIndex];
        }
        for(int m=1;m<MONTHS;m++){
            int totalProfitOfEachMonth=0;
            for(int d=0;d<DAYS;d++){
                totalProfitOfEachMonth+=profit[m][d][cIndex];
            }
            if(totalProfitOfEachMonth>profitOfBestMonth){
                profitOfBestMonth=totalProfitOfEachMonth;
                bestMonthIndex=m;
            }
        }
        return months[bestMonthIndex];
    }

    public static int consecutiveLossDays(String comm) {
        int cIndex=-1;
        for(int c=0;c<COMMS;c++){
            if(comm.equals(commodities[c])){
                cIndex = c;
                break;
            }
        }if(cIndex==-1){ return -1;}
        int counter=0;
        int maxStreak=0;
        for(int m=0;m<MONTHS;m++){
            for(int d=0;d<DAYS;d++){
                if(profit[m][d][cIndex]<0){
                    counter++;
                }else{
                    counter=0;
                }if(counter>maxStreak) {
                    maxStreak = counter;
                }
            }
        }
        return maxStreak;
    }

    public static int daysAboveThreshold(String comm, int threshold) {
        int cIndex=-1;
        for(int c=0;c<COMMS;c++){
            if(comm.equals(commodities[c])){
                cIndex = c;
                break;
            }
        }if(cIndex==-1){ return -1;}
        int counter=0;
        for(int m=0;m<MONTHS;m++){
            for(int d=0;d<DAYS;d++) {
                if(profit[m][d][cIndex]>threshold){
                    counter++;
                }
            }
        }
        return counter;
    }

    public static int biggestDailySwing(int month) {
        int maxDailySwing=0;
        if(month<0||month>11){
            return -99999;
        }else{
            int profitOfLastDay=0;
            for(int c=0;c<COMMS;c++) {
                profitOfLastDay+=profit[month][0][c];
            }
            for(int d = 1; d < DAYS; d++) {
                int profitOfDay=0;
                for (int c=0;c<COMMS;c++) {
                    profitOfDay+=profit[month][d][c];
                }
                int swing=profitOfDay-profitOfLastDay;
                profitOfLastDay=profitOfDay;
                if(swing<0){
                    swing=swing*-1;
                }
                if(swing>maxDailySwing){
                    maxDailySwing=swing;
                }
            }
        }
        return maxDailySwing;
    }

    public static String compareTwoCommodities(String c1, String c2) {
        int cIndex1 = -1;
        int cIndex2 = -1;
        for (int c = 0; c < COMMS; c++) {
            if (c1.equals(commodities[c])) {
                cIndex1 = c;
            }
            if (c2.equals(commodities[c])) {
                cIndex2 = c;
            }
        }
        if (cIndex1 == -1 || cIndex2 == -1) {
            return "INVALID_COMMODITY";
        }
        int profitForComm1 = 0;
        int profitForComm2 = 0;
        for (int m = 0; m < MONTHS; m++) {
            for (int d = 0; d < DAYS; d++) {
                profitForComm1 += profit[m][d][cIndex1];
                profitForComm2 += profit[m][d][cIndex2];
            }
        }
        if (profitForComm1 > profitForComm2) {
            return "C1 is better by " + (profitForComm1 - profitForComm2);

        } else if (profitForComm2 > profitForComm1) {
            return "C2 is better by " + (profitForComm2 - profitForComm1);
        } else {
            return "Equal";
        }
    }

    public static String bestWeekOfMonth(int month) {
        if (month < 0 || month > 11) {
            return "INVALID_MONTH";
        }
        int weekCount=1;
        int bestWeek=1;
        int profitOfEachWeek=0;
        int profitOfBestWeek=0;
        for(int d = 0; d < DAYS; d++) {
            for (int c = 0; c < COMMS; c++) {
                profitOfEachWeek+=profit[month][d][c];
            }
            if((d+1)%7==0){
                if(weekCount==1){
                    profitOfBestWeek = profitOfEachWeek;
                }else if (profitOfEachWeek > profitOfBestWeek) {
                    profitOfBestWeek = profitOfEachWeek;
                    bestWeek = weekCount;
                }
                profitOfEachWeek = 0;
                weekCount++;
            }
        }
        return "Week "+bestWeek;
    }

    public static void main(String[] args) {
        loadData();
        System.out.println("Data loaded – ready for queries");
    }
}

