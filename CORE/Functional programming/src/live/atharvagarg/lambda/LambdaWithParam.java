package live.atharvagarg.lambda;
interface Bakri{
    void say(int k, String sound);
}
public class LambdaWithParam {
    static void main() {
        Bakri bakri=( k, sound)->{
            for (int i=0;i<=k;i++){
                System.out.println(sound);
            }
        };
        bakri.say(4,"me....");
    }
}
