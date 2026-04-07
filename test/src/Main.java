class Main{
    static void main() {
        int i=10;
        System.out.println("i="+i+" nhfdgsfgd ");
        String name="Lalan";
        System.out.println("name="+name);
        int k=1;
        while(k<=10){
            System.out.println(k);
            k=k+1;
        }
        System.out.println("----------------");
        for(int j=1;j<=10;j++){
            System.out.println(j);
        }
        System.out.println("----------------");
        int a=2;
        while (a<=10){
            System.out.println(a);
            a=a+2;
        }
        //j++   ++j   j=j+1
        System.out.println("----------------");
        for(int j=1;j<=10;j=j+2){
            System.out.println(j);
        }
        long p=2147483647;
        System.out.println(p+10);
        int u=10;
        if(u%2!=0){
            System.out.println("Odd");
        }else {
            System.out.println("Even");
        }
    }
}