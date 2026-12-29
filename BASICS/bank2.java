class bank2
{
    public static void main (String[] args)
    {
        int balance = 75000;
        int amount = 73000;
        boolean pancard = true;
        int bankcode = 1;

        if(amount<=balance)
        {
            if(amount < 50000 || pancard==true)
            {
                balance -= amount;
                System.out.println("transaction Successfull");
                System.out.println("Your current Balance: "+ balance);

                if(bankcode==1)
                {
                    int minbalance = 10000;
                    if(balance<minbalance)
                    {
                        int depositbal = minbalance-balance;
                        System.out.println("your minimum balance is low please deposit:"+depositbal);
                    }
                }
                else if(bankcode == 3 || bankcode == 4)
                {
                    int minbalance1 = 5000;
                    if(balance<minbalance1)
                    {
                        int depositbal1 = minbalance1-balance;
                        System.out.println("your minimum balance is low please deposit:"+depositbal1);
                    }
                }
            }
            else
            {
                System.out.println("Link Pan Card");
            }
        }
        else
        {
            System.out.println("Insufficent balance");
        }
    }
}