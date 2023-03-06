package observer;

class ObserverImpl implements Observer {
	private String state = "";

	public void update(Subject s) {
		state = s.getState();
		System.out.println("Update received from Subject, state changed to : "
				+ state);
	}
}
