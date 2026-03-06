class Student{
    int roll;
    String sname;
    double marks;
    Student(int r, String sn, double m){
        this.roll = r;
        this.sname = sn;
        this.marks = m;
    }

    @Override
    public String toString(){
        return "RollNo: "+roll+" Name: "+sname+" Marks: "+marks;
    }
}
