package jmri.jmrix.can.cbus.swing.console;

import jmri.jmrix.can.CanSystemConnectionMemo;
import jmri.jmrix.can.TrafficControllerScaffold;
import jmri.util.JUnitUtil;

import org.junit.jupiter.api.*;

/**
 * Test simple functioning of CbusConsolePacketPane
 *
 * @author Paul Bender Copyright (C) 2016
 * @author Steve Young Copyright (C) 2020
*/
@jmri.util.junit.annotations.DisabledIfHeadless
public class CbusConsolePacketPaneTest  {

    @Test
    public void testCbusConsolePacketPaneCtor() {

        CbusConsolePacketPane t = new CbusConsolePacketPane(mainConsolePane);
        Assertions.assertNotNull(t);
        
    }
    
    @Test
    public void testHiddenPaneFilledWhenShown() throws ReflectiveOperationException {
        CbusConsolePacketPane t = new CbusConsolePacketPane(mainConsolePane);
        java.lang.reflect.Field f = CbusConsolePacketPane.class.getDeclaredField("lastRxDataFields");
        f.setAccessible(true);
        javax.swing.JTextField[] data = (javax.swing.JTextField[]) f.get(t);
        t.setVisible(false);
        jmri.jmrix.can.CanReply r = new jmri.jmrix.can.CanReply(new int[]{0x90, 0x00, 0x01, 0x00, 0x05});
        t.setLastReceived(r);
        Assertions.assertEquals("", data[0].getText(), "hidden pane not filled");
        t.setVisible(true);
        Assertions.assertEquals("144", data[0].getText(), "filled when shown");
        Assertions.assertEquals("5", data[4].getText());
        t.setLastReceived(new jmri.jmrix.can.CanReply(new int[]{0x91, 0x00, 0x01, 0x00, 0x06}));
        Assertions.assertEquals("145", data[0].getText(), "shown pane filled at once");
    }

    private CanSystemConnectionMemo memo = null;
    private TrafficControllerScaffold tc = null;
    private CbusConsolePane mainConsolePane = null;

    @BeforeEach
    public void setUp() {
        JUnitUtil.setUp();
        memo = new CanSystemConnectionMemo();
        tc = new TrafficControllerScaffold();
        memo.setTrafficController(tc);
        mainConsolePane = new CbusConsolePane();
        mainConsolePane.initComponents(memo,false);
    }

    @AfterEach
    public void tearDown() {
        Assertions.assertNotNull(mainConsolePane);
        mainConsolePane.dispose();
        Assertions.assertNotNull(tc);
        tc.terminateThreads();
        Assertions.assertNotNull(memo);
        memo.dispose();
        mainConsolePane = null;
        tc = null;
        memo = null;
        
        JUnitUtil.tearDown();
    }


}
