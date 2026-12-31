package EnumRelook;

enum lap{
    Mac(2000), Dell(500) ,HP(399), Lenovo;
    private int price;
    lap(int price){
        this.price = price;
    }
    lap(){
        price = 100;
    }
    //we can't use public constructor

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
} class test{
    public static void main(String[] args) {
        for (lap lap : lap.values()){
            System.out.println(lap+" "+lap.getPrice());
        }
    }
}