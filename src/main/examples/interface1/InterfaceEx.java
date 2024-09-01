package interface1;

public interface InterfaceEx {

	int age = 12;

	int getAge();

	default int getAve() {
		return 2;
	}
}
