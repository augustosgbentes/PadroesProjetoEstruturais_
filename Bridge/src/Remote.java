public abstract class Remote {
    protected final Device device;
    protected Remote(Device device) { this.device = device; }
    public void togglePower() { if (device.isEnabled()) device.disable(); else device.enable(); }
    public void volumeUp() { device.setVolume(device.getVolume() + 5); }
    public void volumeDown() { device.setVolume(device.getVolume() - 5); }
}
