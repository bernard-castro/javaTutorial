package io;

/* This program accepts 3 arguments from the user, displays an error
	ant terminates if not 3*/

class SystemErr
{
	public static void main (String args[])
	{
		if (args.length != 3)
		{
			System.err.print("You must enter 3 arguments.");//like System.out
			System.exit(0);
		}
		for(int i = 0; i<args.length;i++)
			System.out.println(args[i]);
	}
}