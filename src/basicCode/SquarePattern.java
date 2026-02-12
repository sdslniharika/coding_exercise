package basicCode;

public class SquarePattern {
    public void pattern(int row,int col)
    {
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
