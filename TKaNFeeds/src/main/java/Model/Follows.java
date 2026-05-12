package Model;

public class Follows {
	private boolean ngFollow;
	private boolean banFollow;
	public Follows(){
		
	}
	public Follows(boolean ngFollow, boolean banFollow) {
		super();
		this.ngFollow = ngFollow;
		this.banFollow = banFollow;
	}
	public boolean isNgFollow() {
		return ngFollow;
	}
	public void setNgFollow(boolean ngFollow) {
		this.ngFollow = ngFollow;
	}
	public boolean isBanFollow() {
		return banFollow;
	}
	public void setBanFollow(boolean banFollow) {
		this.banFollow = banFollow;
	}
	
	
}
