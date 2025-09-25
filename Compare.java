public class Compare{
    public static void main(String[]args){
    int x=11;
    int y=23;
    int div=x/y;
    double a=12.345;
    double b=7.655;
    double div2=a/b;

    System.out.println("div="+div);
    System.out.print("div2="+div2);
    
    if(div==div2){
        System.out.println("both the results are equal");
    }
    else{
        System.out.println("both the results are not equal"); 
    }
    }
}
