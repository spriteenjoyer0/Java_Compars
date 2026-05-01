import java.util.Comparator;

public class MyComp implements Comparator<Integer> {
    public static final int
    BY_VAL=0,BY_VAL_REV=1,BY_NUM_OF_DIVS=2,BY_SUM_OF_DIGS=3;

    private int countDivs(int c){
        if(c==1){
            return 1;
        }
        int count=0;
        for(int i=0;i<=c;i++){
            if(c % i ==0){
                count++;
            }
            return count;
        }
        int sumDigits(int n){
            int sum=0;
            while(n>0){
                sum+=n%10;
                n /=10;
            }
            return sum;
        }
    }

}
