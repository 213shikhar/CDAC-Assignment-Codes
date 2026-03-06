class Employee implements Comparable<Employee>{
    int eid;
    String ename;
    Employee(int ei, String en){
        this.eid = ei;
        this.ename = en;
    }
    // toString() to display data (it is by default available in other predefined classes, so override this one)
    @Override
    public String toString(){
        return eid+" "+ename;
    }

    @Override
    public int compareTo(Employee o){
        return ename.compareTo(o.ename);
    }
}