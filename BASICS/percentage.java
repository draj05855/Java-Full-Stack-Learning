class percentage
{
    public static void main(String[] args)
    {
        int phy = 85;
        int chem = 90;
        int math = 88;
        int opt = 60;

        int total = phy + chem + math + opt;
        float perc = (total/400.0f)*100; 
        System.out.println("Percentage of the Student is : "+ perc);
    }
}