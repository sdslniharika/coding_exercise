package basicCode;

public class RightAnglePattern {
    public void rightPattern(int row,int col)
    {
        for(int i=1;i<=row;i++)
        {
            for (int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
