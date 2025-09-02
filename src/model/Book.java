package model;

public class Book {

	private int bId;
	private String bNm, bAu;
	private double bPr;

	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Book(int bId, String bNm, String bAu, double bPr) {
		super();
		this.bId = bId;
		this.bNm = bNm;
		this.bAu = bAu;
		this.bPr = bPr;
	}

	public int getbId() {
		return bId;
	}

	public void setbId(int bId) {
		this.bId = bId;
	}

	public String getbNm() {
		return bNm;
	}

	public void setbNm(String bNm) {
		this.bNm = bNm;
	}

	public String getbAu() {
		return bAu;
	}

	public void setbAu(String bAu) {
		this.bAu = bAu;
	}

	public double getbPr() {
		return bPr;
	}

	public void setbPr(double bPr) {
		this.bPr = bPr;
	}

}
