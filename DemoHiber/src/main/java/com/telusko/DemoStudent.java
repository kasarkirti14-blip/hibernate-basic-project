package com.telusko;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class DemoStudent {
    @Id
    private  int  rollNo;
    private  String sName;
    private  int aAge;

    public String getsName() {
        return sName;
    }

    public void setsName(String sName) {
        this.sName = sName;
    }

    public int getaAge() {
        return aAge;
    }

    public void setaAge(int aAge) {
        this.aAge = aAge;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    @Override
    public String toString() {
        return "DemoStudent{" +
                "rollNo=" + rollNo +
                ", sName='" + sName + '\'' +
                ", aAge=" + aAge +
                '}';
    }
}
