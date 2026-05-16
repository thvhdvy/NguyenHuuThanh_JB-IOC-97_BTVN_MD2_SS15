package LT02_QuanLyMonHoc;

import java.util.ArrayList;

public class SubjectManager <T>{
    private ArrayList<T> list;
    public SubjectManager(){
        this.list = new ArrayList<>();
    }

    public ArrayList<T> getList() {
        return list;
    }

    public void setList(ArrayList<T> list) {
        this.list = list;
    }

    public void add(T t){
        this.list.add(t);
    }

    public void remove(T t){
        this.list.remove(t);
    }

    public T get(int index){
        return this.list.get(index);
    }

    public void update(int index, T t){
        this.list.set(index, t);
    }

    public void display()
    {
        for(T t : this.list)
            System.out.println(t.toString());
    }
}
