class percentage3
{
    public static void main(String[] args)
    {
        int p = 90; int c = 59; int m = 76; int o = 100;

        int total = 0;
        float perc = 0;

        if(p<35 || c<35 || m<35 || o<35)
        {
            System.out.println("Failed");
            if(p<35){System.out.println("Fail in physics");}
            if(c<35){System.out.println("Fail in chemistry");}
            if(m<35){System.out.println("Fail in Maths");}
            if(o<35){System.out.println("Fail in Optional");}
        }else{
            total = p+c+m+o;
            perc = (total/400.0f)*100;
            if(perc<60)
            {
                System.out.println("Second-class"+perc);
            }
            else if(perc<80)
            {
                System.out.println("First-class"+perc);
            }else{
                System.out.println("Destinction"+perc);
            }
        }
    }
}