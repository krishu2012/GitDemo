package exceptionHandling;

public class MultipleCatchBlocks {

	public static void main(String[] args) {
		
		System.out.println("progrm is started");
		
		String s = null;
		
		try
		{
			System.out.println(s.length());
		}
		/*catch (ArithmeticException e)
		{
			System.out.println("Handle exception.....");
			System.out.println(e.getMessage());
		}
		catch (NullPointerException e)
		{
			System.out.println("Handle exception.....");
			System.out.println(e.getMessage());
		}
		catch (NumberFormatException e)
		{
			System.out.println("Handle exception.....");
			System.out.println(e.getMessage());
		}*/
		catch (Exception e)
		{
			System.out.println("Handle exception.....");
			System.out.println(e.getMessage());
		}
		System.out.println("Program finished..");

	}

}
