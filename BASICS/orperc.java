class orperc{
    public static void main(String[] args)
    {
        int p = 78;
        int c = 30;
        int m = 98;
        int o = 67;

        int total = p+c+m+o;

        if(p<35||c<35||m<35||o<35)
        {
            System.out.println("Failed");
        }else{
            double perc = (total/400.0f)*100;
            System.out.println("percentage is :"+perc);
        }
    }
}