public class BasicRemote extends Remote {
    public BasicRemote(Device device) { super(device); }
    public String status() {
        return device.name() + " ligado=" + device.isEnabled() + " volume=" + device.getVolume();
    }
}
