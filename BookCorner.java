
/**
 * Write a description of class BookCorner here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BookCorner
{
    public static void main(String[] args){
    String[] categories={"Fiction", "Nepali"};
    String[][] titles=new String[2][1];
    double[][] prices=new double[2][1];
    titles[0][0]="Asahamati-5";
    prices[0][0]=750.0;
    titles[1][0]="Seto Bagh";
    prices[1][0]=500.0;
    for(int i=0; i<categories.length; i++)
    {
        System.out.println("Category: " + categories[i]);
        for(int j=0; j<titles[i].length; j++)
        {
         String name=titles[i][j];
         if(name!=null)
         {
             System.out.printf("Title: %s%n Price: %2f%n", name, prices[i][j]);
         }
        }
        System.out.println();
    }
    }
}