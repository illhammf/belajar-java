package project_ecocycle.pertemuan_13.gaya;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Rectangle;

import javax.swing.JPanel;
import javax.swing.Scrollable;

// Panel di dalam JScrollPane yang lebarnya selalu mengikuti jendela.
// Interface Scrollable memberi tahu JScrollPane cara menggulirnya.
class PanelGulir extends JPanel implements Scrollable {

    PanelGulir() {
        super(new BorderLayout());
    }

    @Override
    public Dimension getPreferredScrollableViewportSize() {
        return getPreferredSize();
    }

    @Override
    public boolean getScrollableTracksViewportWidth() {
        return true;
    }

    @Override
    public boolean getScrollableTracksViewportHeight() {
        return false;
    }

    @Override
    public int getScrollableUnitIncrement(Rectangle terlihat, int arah, int putaran) {
        return 18;
    }

    @Override
    public int getScrollableBlockIncrement(Rectangle terlihat, int arah, int putaran) {
        return terlihat.height - 40;
    }
}
