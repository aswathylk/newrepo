package exception;

public class CustomException {

	public static void main(String[] args) throws VotingException
	{
		int age=15;
		if(age>18)
		{
			System.out.println("eligible vfor voting");// TODO Auto-generated method stub
		}
		else
		{
			throw new VotingException("not eligible");
		}

	}

}
