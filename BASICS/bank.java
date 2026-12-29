class bank
{
    public static void main(String[] args)
    {
        int amount = 65000;
        int balance = 100000;
        boolean pancard = true; 

        if(balance>=amount)
        {
            if(amount < 50000 || pancard==true)
            {
                balance -= amount;
                System.out.println("transaction succesfull");
                System.out.println("Your Balance is : "+balance);
            }else{
                System.out.println("Link Pan Card");
            }
        }
        else
        {
            System.out.println("Insufficent balance");
        }
    }
}