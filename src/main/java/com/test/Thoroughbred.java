package com.test;
import java.time.LocalDate;
import java.time.Period;

public class Thoroughbred {
    // 私有属性
    private Thoroughbred mother;
    private Thoroughbred father;
    private LocalDate birthday;

    // 构造方法
    public Thoroughbred(Thoroughbred mother, Thoroughbred father, LocalDate birthday) {
        this.mother = mother;
        this.father = father;
        this.birthday = birthday;
    }

    // 获取当前年龄
    public int getCurrentAge() {
        if (birthday == null) {
            return 0;
        }
        return Period.between(birthday, LocalDate.now()).getYears();
    }

    // 获取父亲
    public Thoroughbred getFather() {
        return father;
    }

    // 获取母亲
    public Thoroughbred getMother() {
        return mother;
    }

    // 可选的 setter 方法（根据需求添加）
    public void setMother(Thoroughbred mother) {
        this.mother = mother;
    }

    public void setFather(Thoroughbred father) {
        this.father = father;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public LocalDate getBirthday() {
        return birthday;
    }
}