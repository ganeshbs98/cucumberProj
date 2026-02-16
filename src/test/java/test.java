public class test {
    private String name;
    private test(String name){
        this.name=name;

    }

    public String getName(){
        return this.name;
    }
    public static test gettest(String name){
        return new test(name);
    }
}
