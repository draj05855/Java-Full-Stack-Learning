class discountshirtpant
{
    public static void main(String[] args)
    {
        int s1 = 1200  , s2 = 1500 , s3 = 1000;
        int p1 = 2000  , p2 = 1800 , p3 = 1500;

        int totalshirt = s1+s2+s3;
        int totalpant = p1+p2+p3;
        int totalprice = totalshirt+totalpant;

        int shirtdiscount = totalshirt*15/100;
        int pantdiscount = totalpant*20/100;

        if(totalshirt>=3000)
        {
            shirtdiscount = totalshirt*30/100;

        }
        if(totalpant>=5000)
        {
            pantdiscount = totalpant*40/100;
        }
        int discountprice = totalprice-(shirtdiscount+pantdiscount);
        int totaldiscount = totalprice - discountprice;

        System.out.println("The total price is : "+ totalprice);
        System.out.println("Total price after discount :" +discountprice);
        System.out.println("Total  discount :" +totaldiscount);
        
    }
}