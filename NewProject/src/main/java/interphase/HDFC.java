package interphase;

public class HDFC implements RBI
{

	public static void main(String[] args)
	{
		HDFC obj=new HDFC();
		obj.recurringDeposit(2000, 3);
		

	}

	@Override
	public void recurringDeposit(int amount, int duration)
	{
		int monthlyInstallment = amount;
        int months = duration * 12;
        double maturityAmount = (monthlyInstallment * months) + 
                (monthlyInstallment * months * (months + 1) * interestrate) / (2 * 12 * 100);
        System.out.println("Recurring Deposit Details:");
        System.out.println("Monthly Deposit: ₹" + monthlyInstallment);
        System.out.println("Duration: " + duration + " years");
        System.out.println("Interest Rate: " + (interestrate * 100) + "%");
        System.out.println("Maturity Amount: ₹" +maturityAmount);
    }

	}

	
