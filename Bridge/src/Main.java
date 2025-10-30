public class Main {
    public static void main(String[] args) {
        Device tv = new TV();
        Remote basic = new BasicRemote(tv);
        basic.togglePower();
        basic.volumeUp();
        System.out.println(((BasicRemote) basic).status());

        Device radio = new Radio();
        AdvancedRemote adv = new AdvancedRemote(radio);
        adv.togglePower();
        adv.volumeUp();
        adv.mute();
        System.out.println(adv.status());
    }
}
