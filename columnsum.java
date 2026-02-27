public class ColumnSum {
    public static void main(String[] args) {

        int a[][]={{1,2,3},{4,5,6}};

        for(int i=0;i<3;i++){
            int sum=0;
            for(int j=0;j<2;j++){
                sum+=a[j][i];
            }
            System.out.println("Column "+i+" Sum = "+sum);
        }
    }
}