package ClassRoomProbleams.PackageAndInput.OOPS;

public class StudentProperties {
private int StudentId;
private String StudentName;
private String StudentClass;
private int StudentMarks;

public void setStudentProp(int Sid,String Sname,String Sclass,int Smarks) {
	StudentId=Sid;
	StudentName=Sname;
	StudentClass=Sclass;
	StudentMarks=Smarks;
	
}
public int getStudentId() {
	return StudentId;
}
public String getStudentName() {
	return StudentName;
}

public String getStudentClass() {
	return StudentClass;
}

public int getStudentMarks() {
	return StudentMarks;
}


}
