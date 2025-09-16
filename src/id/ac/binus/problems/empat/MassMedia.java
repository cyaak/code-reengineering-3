package id.ac.binus.problems.empat;

/*
 * 
 * Smell code			: wide hierarchy 
 * potential cause(s)	: magazine dan newspaper sifatnya atau behaviournya sama dengan massmedia.
 * solution(s)			: magazine dan newspaper diubah menjadi object sehingga tidak ada subclass lagi.
 * 
 * smell code 			: unfactored hierarchy
 * cause 				: magazine dan newspaper memiliki method yang sama
 * solution				: membuat parentclass yang menampung method2 pada subclassnya
 * 
 * 
 */

public class MassMedia {

	private int name;
	private int releaseDate;
	private String publisher;
	public MassMedia(int name, int releaseDate, String publisher) {
		super();
		this.name = name;
		this.releaseDate = releaseDate;
		this.publisher = publisher;
	}
	public void reading() {
		
	}
	
}
