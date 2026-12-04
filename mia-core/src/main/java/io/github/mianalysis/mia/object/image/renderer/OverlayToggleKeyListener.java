package io.github.mianalysis.mia.object.image.renderer;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import ij.ImagePlus;

public class OverlayToggleKeyListener implements KeyListener {
    final protected ImagePlus ipl;

    public OverlayToggleKeyListener(ImagePlus ipl) {
        super();
        this.ipl = ipl;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        String keyText = KeyEvent.getKeyText(e.getKeyCode());

        switch (keyText) {
            case "F12":
                ipl.toggleOverlay();
                return;
            }
        }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
