class percentage2
{
    public static void main(String[] args)
    {
        int p = 87;
        int c = 48;
        int m = 87;
        int o = 95;
        int total = p+c+m+o;
        float perc = 0;

        int count = 0;

        if(p<35){
            count +=1;
        }
        if(c<35){
            count+=1;
        }
        if(m<35){
            count+=1;
        }
        if(o<35){
            count+=1;
        }

        if(count!=0)
        {
            System.out.println("Student is fail");
        }
        else
        {
             perc = (total/400.0f)*100;
            System.out.println("Percentage of student is :"+perc);
        }
    }
}