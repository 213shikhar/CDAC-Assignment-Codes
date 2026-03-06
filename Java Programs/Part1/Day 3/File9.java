public class File9 {
    public static void main(String [] args)    {
    double t[]={23.4, 31.2, 29.54, 28.0, 33.21, 18.22, 27.23};
    String d[]={"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
    System.out.println();
    double max = t[0];
    int index = 0;
    for(int i=1; i<t.length; i++){
        if(t[i]>max){
            max = t[i];
            index = i;
        }
    }
    System.out.println("Day with max temp: "+d[index] + " With temp: "+max);
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Day 3> java File9      

Day with max temp: Thursday With temp: 33.21 */