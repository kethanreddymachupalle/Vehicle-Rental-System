package model;

public class User {

    private String username;
    public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public boolean isHasLicense() {
		return hasLicense;
	}

	public void setHasLicense(boolean hasLicense) {
		this.hasLicense = hasLicense;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public void setAge(int age) {
		this.age = age;
	}
	private String mobile;
    private String email;
    private int age;
    private boolean hasLicense;

    public User(String username, String mobile, String email, int age, boolean hasLicense) {
        this.username = username;
        this.mobile = mobile;
        this.email = email;
        this.age = age;
        this.hasLicense = hasLicense;
    }

    public int getAge() { return age; }
    public boolean hasLicense() { return hasLicense; }
    public String getUsername() { return username; }
}
