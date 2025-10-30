public class TV implements Device {
    private boolean on;
    private int volume = 10;
    public boolean isEnabled() { return on; }
    public void enable() { on = true; }
    public void disable() { on = false; }
    public int getVolume() { return volume; }
    public void setVolume(int value) { volume = Math.max(0, Math.min(100, value)); }
    public String name() { return "TV"; }
}
