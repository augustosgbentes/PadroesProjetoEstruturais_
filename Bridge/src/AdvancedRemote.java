public class AdvancedRemote extends Remote {
    public AdvancedRemote(Device device) { super(device); }
    public void mute() { device.setVolume(0); }
    public String status() {
        return "[Avançado] " + device.name() + " ligado=" + device.isEnabled() + " volume=" + device.getVolume();
    }
}
