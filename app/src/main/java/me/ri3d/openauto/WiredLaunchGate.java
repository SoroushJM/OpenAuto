package me.ri3d.openauto;

/** Consumed only by a visible, focused launcher after USB transport setup. */
final class WiredLaunchGate {
    private boolean pending;

    void begin() { pending = true; }
    void clear() { pending = false; }

    boolean take(boolean wired, ConnectionManager.Phase phase, boolean resumed, boolean focused) {
        if (!pending || !wired || !resumed || !focused) return false;
        switch (phase) {
            case CONNECTING:
            case VERSION:
            case HANDSHAKE:
            case DISCOVERY:
            case READY:
            case PROJECTING:
                pending = false;
                return true;
            default:
                return false;
        }
    }
}
