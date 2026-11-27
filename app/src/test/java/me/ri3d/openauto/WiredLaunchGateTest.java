package me.ri3d.openauto;

import org.junit.Test;
import static org.junit.Assert.*;
import static me.ri3d.openauto.ConnectionManager.Phase.*;

public class WiredLaunchGateTest {
    @Test public void bothPermissionStagesStayOnLauncher() {
        WiredLaunchGate gate = new WiredLaunchGate();
        gate.begin();
        assertFalse(gate.take(true, USB_PERMISSION, true, true));
        assertFalse(gate.take(true, USB_SWITCHING, true, true));
        assertFalse(gate.take(true, USB_PERMISSION, true, true));
        assertTrue(gate.take(true, CONNECTING, true, true));
        assertFalse(gate.take(true, PROJECTING, true, true));
    }

    @Test public void settingsBackgroundAndDialogCannotConsumeOpening() {
        WiredLaunchGate gate = new WiredLaunchGate();
        gate.begin();
        assertFalse(gate.take(true, CONNECTING, false, true));
        assertFalse(gate.take(true, READY, true, false));
        assertTrue(gate.take(true, PROJECTING, true, true));
        assertFalse(gate.take(true, READY, true, true));
    }

    @Test public void terminalAndWirelessStatesDoNotOpenProjection() {
        WiredLaunchGate gate = new WiredLaunchGate();
        gate.begin();
        assertFalse(gate.take(false, CONNECTING, true, true));
        assertFalse(gate.take(true, ERROR, true, true));
        assertFalse(gate.take(true, IDLE, true, true));
        gate.clear();
        assertFalse(gate.take(true, CONNECTING, true, true));
        gate.begin();
        assertTrue(gate.take(true, HANDSHAKE, true, true));
    }
}
