package ClassRoomProbleams.PackageAndInput.OOPS;

public class Netflix {
private int UserId;
private String UserPass;
private String UserName;
private long UserMobileNumber;
public void SetUserProperties(int Uid,String UPass, String Uname,long UMob) {
	UserId=Uid;
	UserPass=UPass;
	UserName=Uname;
	UserMobileNumber=UMob;
	
}
public int GetUserId() {
	return UserId;
}
public String GetUserPass() {
	return UserPass;
}
public String GetUserName() {
	return UserName;
}
public long GetUserMobileNumber() {
	return UserMobileNumber;
}
public void ShowUserDetails(Netflix a) {

	System.out.println("WELCOME TO NETFLEX");
	System.out.println("User Id 			:"+a.GetUserId());
	System.out.println("User Name 			:"+a.GetUserName());
	System.out.println("User Mobile Number  :"+a.GetUserMobileNumber());
}
}
