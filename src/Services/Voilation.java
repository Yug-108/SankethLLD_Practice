package Services;

public class Voilation {
	
	private String msg;

	private Voilation(String msg) {
		super();
		this.msg = msg;
	}
	
	public static Voilation of(String msg) {
		return new Voilation(msg);
	}

	public String getMsg() {
		return msg;
	}

	
	
}
