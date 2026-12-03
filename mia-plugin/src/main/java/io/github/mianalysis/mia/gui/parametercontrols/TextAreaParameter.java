package io.github.mianalysis.mia.gui.parametercontrols;

import ij.Prefs;
import io.github.mianalysis.mia.gui.GUI;
import io.github.mianalysis.mia.module.core.OutputControl;
import io.github.mianalysis.mia.object.parameters.abstrakt.CaretReporter;
import io.github.mianalysis.mia.object.parameters.abstrakt.ParameterControl;
import io.github.mianalysis.mia.object.parameters.text.TextAreaP;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JEditorPane;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.text.Document;
import javax.swing.text.PlainDocument;
import org.fife.ui.rsyntaxtextarea.RSyntaxTextArea;
import org.fife.ui.rsyntaxtextarea.SyntaxConstants;
import org.fife.ui.rtextarea.RTextScrollPane;

public class TextAreaParameter
    extends ParameterControl
    implements CaretReporter, FocusListener
{

    protected JPanel control;
    protected int caretPosition = 0;

    private JLabel resizeBar;
    private RSyntaxTextArea textArea;
    private RTextScrollPane objectsScrollPane;
    private JCheckBox showLineNumbersCheckbox;
    private String prevString = "";
    private int dragStartY;

    public TextAreaParameter(TextAreaP parameter) {
        super(parameter);
        this.prevString = parameter.getRawStringValue();

        createControl(250);
    }

    public TextAreaParameter(TextAreaP parameter, int height) {
        super(parameter);
        this.prevString = parameter.getRawStringValue();

        createControl(height);
    }

    void createControl(int height) {
        control = new JPanel();

        control.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.weightx = 1;
        c.weighty = 1;
        c.fill = GridBagConstraints.BOTH;

        textArea = new RSyntaxTextArea();
        textArea.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_NONE);
        textArea.setCodeFoldingEnabled(true);
        textArea.setAntiAliasingEnabled(true);

        Document document = textArea.getDocument();
        if (document instanceof PlainDocument) {
            document.putProperty(PlainDocument.tabSizeAttribute, 4);
        }

        textArea.putClientProperty(
            JEditorPane.HONOR_DISPLAY_PROPERTIES,
            Boolean.TRUE
        );
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        textArea.setText(parameter.getRawStringValue());
        textArea.addFocusListener(this);
        textArea.setCaretPosition(0);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        objectsScrollPane = new RTextScrollPane(textArea);
        objectsScrollPane.setPreferredSize(new Dimension(0, height));
        objectsScrollPane.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_ALWAYS
        );
        objectsScrollPane.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        objectsScrollPane.getVerticalScrollBar().setUnitIncrement(10);
        objectsScrollPane.getVerticalScrollBar().setValue(0);
        objectsScrollPane.setViewportBorder(BorderFactory.createEmptyBorder());
        control.add(objectsScrollPane, c);

        boolean showLineNumbers = Prefs.get(
            "MIA.TextAreaParameter.showLineNumbers",
            true
        );
        objectsScrollPane.setLineNumbersEnabled(showLineNumbers);


        resizeBar = new JLabel("Drag to resize", SwingConstants.CENTER);
        resizeBar.setPreferredSize(new Dimension(0, 20));
        resizeBar.addMouseListener(
            new MouseListener() {
                public void mousePressed(MouseEvent e) {
                    dragStartY = e.getYOnScreen();
                }

                @Override
                public void mouseClicked(MouseEvent e) {}

                @Override
                public void mouseReleased(MouseEvent e) {}

                @Override
                public void mouseEntered(MouseEvent e) {}

                @Override
                public void mouseExited(MouseEvent e) {}
            }
        );

        resizeBar.addMouseMotionListener(
            new MouseMotionListener() {
                @Override
                public void mouseDragged(MouseEvent e) {
                    int dy = e.getYOnScreen() - dragStartY;
                    dragStartY = e.getYOnScreen();

                    Dimension size = objectsScrollPane.getPreferredSize();
                    size.height = Math.max(50, size.height + dy);
                    objectsScrollPane.setPreferredSize(size);
                    objectsScrollPane.revalidate();
                    control.revalidate();
                }

                @Override
                public void mouseMoved(MouseEvent e) {}
            }
        );

        c.gridy++;
        c.gridy++;
        control.add(resizeBar, c);

        showLineNumbersCheckbox = new JCheckBox(
            "Show line numbers",
            showLineNumbers
        );
        showLineNumbersCheckbox.setPreferredSize(new Dimension(0, 20));
        showLineNumbersCheckbox.addActionListener(
            new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    boolean showLineNumbers = (
                        (JCheckBox) e.getSource()
                    ).isSelected();
                    objectsScrollPane.setLineNumbersEnabled(showLineNumbers);
                    Prefs.set(
                        "MIA.TextAreaParameter.showLineNumbers",
                        showLineNumbers
                    );
                }
            }
        );

        c.gridy++;
        control.add(showLineNumbersCheckbox, c);

    }

    public int getCaretPosition() {
        return caretPosition;
    }

    public void setSyntaxLanguageByExtension(String extension) {
        String language;
        switch (extension) {
            case "groovy":
                language = SyntaxConstants.SYNTAX_STYLE_GROOVY;
                break;
            case "js":
                language = SyntaxConstants.SYNTAX_STYLE_JAVASCRIPT;
                break;
            case "py":
                language = SyntaxConstants.SYNTAX_STYLE_PYTHON;
                break;
            case "rb":
                language = SyntaxConstants.SYNTAX_STYLE_RUBY;
                break;
            case "clj":
                language = SyntaxConstants.SYNTAX_STYLE_CLOJURE;
                break;
            case "bsh":
                language = SyntaxConstants.SYNTAX_STYLE_NONE;
                break;
            case "ijm":
                language = SyntaxConstants.SYNTAX_STYLE_GROOVY;
                break;
            case "yaml":
            case "yml":
                language = SyntaxConstants.SYNTAX_STYLE_YAML;
                break;
            default:
                language = SyntaxConstants.SYNTAX_STYLE_NONE;
                break;
        }

        setSyntaxLanguage(language);
    }

    public void setSyntaxLanguage(String language) {
        textArea.setSyntaxEditingStyle(language);
    }

    public String getSyntaxLanguage() {
        return textArea.getSyntaxEditingStyle();
    }

    @Override
    public JComponent getComponent() {
        return control;
    }

    @Override
    public void updateControl() {
        setSyntaxLanguageByExtension(
            ((TextAreaP) parameter).getLanguageExtension()
        );

        if (!parameter.getRawStringValue().equals(prevString)) {
            this.prevString = parameter.getRawStringValue();

            textArea.setText(parameter.getRawStringValue());
            textArea.setCaretPosition(0);
            textArea.repaint();
        }
    }

    @Override
    public void focusGained(FocusEvent e) {}

    @Override
    public void focusLost(FocusEvent e) {
        caretPosition = textArea.getCaretPosition();
        GUI.addUndo();

        if (!((TextAreaP) parameter).isEditable()) return;

        parameter.setValueFromString(textArea.getText());
        int idx = GUI.getModules().indexOf(parameter.getModule());
        if (
            (idx <= GUI.getLastModuleEval()) &
            !(parameter.getModule() instanceof OutputControl)
        ) GUI.setLastModuleEval(idx - 1);

        updateControl();

        GUI.updateModuleStates(true, parameter.getModule());
        updateControl();
    }
}
