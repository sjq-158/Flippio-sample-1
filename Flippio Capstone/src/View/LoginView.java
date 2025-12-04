package View;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;
import Utility.FontUtil;
import Utility.ResourceLoader;

public class LoginView extends JFrame {
    private JTextField idField;
    private JPasswordField passField;
    private JButton btnSubmitLogin;

    // Signup Components
    private JTextField signNameField;
    private JTextField signIdField;
    private JTextField signRoleField;
    private JPasswordField signPassField;
    private JButton btnSubmitSignup;

    // Navigation and Design
    private CardLayout cardLayout;
    private JPanel cardContainer; // The container inside the purple box
    private final Color COL_WHITE_BG = Color.WHITE;
    private final Color COL_PURPLE_BG = new Color(164, 172, 249); // #A4ACF9
    private final Color COL_BEIGE_INPUT = new Color(235, 207, 178); // #EBCFB2
    private final Color COL_DARK = new Color(23, 20, 29); // #17141D
    private final Font FONT_LABEL = FontUtil.montserrat(15f, Font.BOLD, new Font("Montserrat", Font.BOLD, 15));

    public LoginView() {
        setTitle("Flippio");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 550);
        // Add minimum size to ensure layout doesn't break when scaled too small
        setMinimumSize(new Dimension(650, 450));
        setLocationRelativeTo(null);
        setResizable(true);

        // Window icon
        ImageIcon winIcon = ResourceLoader.loadImageIcon("Logo.png");
        if (winIcon != null) {
            Image scaled = winIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
            setIconImage(scaled);
        } else {
            ImageIcon fallback = ResourceLoader.loadImageIcon("Prototype Design.png");
            if (fallback == null) fallback = ResourceLoader.loadImageIcon("Prototype Design.jpg");
            if (fallback != null) setIconImage(fallback.getImage());
        }

        // Outer White Background
        JPanel outerPanel = new JPanel(new BorderLayout());
        outerPanel.setBackground(COL_WHITE_BG);
        // Padding to create the white border effect around the purple box
        outerPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Rounded Purple Box
        RoundedPanel purpleCard = new RoundedPanel();
        purpleCard.setLayout(new BorderLayout());

        cardLayout = new CardLayout();
        cardContainer = new JPanel(cardLayout);
        cardContainer.setOpaque(false);
        cardContainer.add(createLandingPanel(), "LANDING");
        cardContainer.add(createLoginPanel(), "LOGIN_FORM");
        cardContainer.add(createSignupPanel(), "SIGNUP_FORM");

        purpleCard.add(cardContainer, BorderLayout.CENTER);
        outerPanel.add(purpleCard, BorderLayout.CENTER);

        setContentPane(outerPanel);
        // Apply global Montserrat to the whole view
        FontUtil.applyToTree(getContentPane(), FontUtil.montserrat(12f, Font.PLAIN, getFont()));
    }

    //  LANDING PANEL
    private JPanel createLandingPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();

        // Left: Logo
        JLabel logoLabel = new JLabel();
        ImageIcon icon = null;
        ImageIcon png = ResourceLoader.loadImageIcon("Prototype Design.png");
        if (png == null) png = ResourceLoader.loadImageIcon("Prototype Design.jpg");
        if (png != null) {
            Image scaled = png.getImage().getScaledInstance(260, 130, Image.SCALE_SMOOTH);
            icon = new ImageIcon(scaled);
        }
        if(icon != null){
            logoLabel.setIcon(icon);
        } else {
            logoLabel.setText("Flippio Logo");
            logoLabel.setFont(FontUtil.montserrat(28f, Font.BOLD, new Font("Montserrat", Font.BOLD, 28)));
        }

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.weightx = 0.6;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(logoLabel, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setOpaque(false);

        JButton btnGoToLogin = new RoundedButton("Log In", COL_DARK, Color.WHITE);
        JButton btnGoToCreate = new RoundedButton("Create an Account", new Color(0,0,0,0), COL_DARK);

        // Navigation
        btnGoToLogin.addActionListener(e -> {
            cardLayout.show(cardContainer, "LOGIN_FORM");
            getRootPane().setDefaultButton(btnSubmitLogin);
            SwingUtilities.invokeLater(() -> idField.requestFocusInWindow());
        });

        btnGoToCreate.addActionListener(e -> {
            cardLayout.show(cardContainer, "SIGNUP_FORM");
            getRootPane().setDefaultButton(btnSubmitSignup);
            SwingUtilities.invokeLater(() -> signNameField.requestFocusInWindow());
        });

        buttonPanel.add(btnGoToLogin);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(btnGoToCreate);

        gbc.gridx = 1;
        gbc.weightx = 0.4;
        panel.add(buttonPanel, gbc);

        return panel;
    }

    // LOGIN PANEL
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);

        // Center Content Box
        JPanel centerBox = new JPanel();
        centerBox.setLayout(new BoxLayout(centerBox, BoxLayout.Y_AXIS));
        centerBox.setOpaque(false);
        centerBox.setMaximumSize(new Dimension(400, 600));

        // Logo
        JLabel logoLabel = new JLabel();
        ImageIcon icon = null;
        ImageIcon png = ResourceLoader.loadImageIcon("Prototype Design.png");
        if (png == null) png = ResourceLoader.loadImageIcon("Prototype Design.jpg");
        if (png != null) {
            Image scaled = png.getImage().getScaledInstance(200, 90, Image.SCALE_SMOOTH);
            icon = new ImageIcon(scaled);
        }
        if(icon != null) {
            logoLabel.setIcon(icon);
        } else {
            logoLabel.setText("Flippio");
            logoLabel.setFont(FontUtil.montserrat(30f, Font.BOLD, new Font("Montserrat", Font.BOLD, 30)));
        }
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Inputs
        JLabel lblId = createLabel("ID Number:");
        idField = createBeigeField();

        JLabel lblPass = createLabel("Password:");
        passField = createBeigePasswordField();

        // Submit Button
        btnSubmitLogin = new RoundedButton("Sign In", COL_DARK, Color.WHITE);
        btnSubmitLogin.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Back Button
        JButton btnBack = createBackButton();

        // keyboard
        idField.addActionListener(e -> passField.requestFocusInWindow());
        passField.addActionListener(e -> btnSubmitLogin.doClick());

        // Top Bar (Back Button)
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.setOpaque(false);
        topBar.add(btnBack);

        // Assemble Center Box
        centerBox.add(logoLabel);
        centerBox.add(Box.createVerticalStrut(30));
        centerBox.add(lblId);
        centerBox.add(Box.createVerticalStrut(5));
        centerBox.add(idField);
        centerBox.add(Box.createVerticalStrut(15));
        centerBox.add(lblPass);
        centerBox.add(Box.createVerticalStrut(5));
        centerBox.add(passField);
        centerBox.add(Box.createVerticalStrut(30));
        centerBox.add(btnSubmitLogin);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        panel.add(topBar, gbc);

        gbc.gridy = 1;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 50, 0, 50);
        panel.add(centerBox, gbc);

        return panel;
    }

    // SIGNUP PANEL
    private JPanel createSignupPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();

        // LEFT SIDE (Inputs)
        JPanel formBox = new JPanel();
        formBox.setLayout(new BoxLayout(formBox, BoxLayout.Y_AXIS));
        formBox.setOpaque(false);
        formBox.setBorder(new EmptyBorder(20, 40, 20, 20));

        // Back Button
        JButton btnBack = createBackButton();
        btnBack.setAlignmentX(Component.LEFT_ALIGNMENT);
        formBox.add(btnBack);
        formBox.add(Box.createVerticalStrut(20));

        // Fields
        signNameField = addLabelAndField(formBox, "Name:");
        signIdField = addLabelAndField(formBox, "ID Number:");
        signRoleField = addLabelAndField(formBox, "Student / Teacher:");

        formBox.add(createLabel("Password:"));
        formBox.add(Box.createVerticalStrut(5));
        signPassField = createBeigePasswordField();
        formBox.add(signPassField);

        // Add form to Left side
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.weightx = 0.5;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(formBox, gbc);

        // RIGHT SIDE (Profile + Button)
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setOpaque(false);

        // 1. Profile Drawing Canvas
        JPanel profileCanvas = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();

                // Dynamic centering
                int cx = w / 2;
                int cy = h / 2;

                double scale = Math.min(w, h) / 350.0;
                if (scale < 0.5) scale = 0.5;

                int headSize = (int)(100 * scale);
                int bodyW = (int)(150 * scale);
                int bodyH = (int)(120 * scale);
                int offsetHead = (int)(80 * scale);
                int offsetBody = (int)(25 * scale);

                g2.setColor(COL_DARK);

                // Head
                g2.fillOval(cx - (headSize/2), cy - offsetHead, headSize, headSize);
                // Body
                g2.fillRoundRect(cx - (bodyW/2), cy + offsetBody, bodyW, bodyH, 90, 90);
            }
        };
        profileCanvas.setOpaque(false);

        // 2. Sign Up Button
        btnSubmitSignup = new RoundedButton("Sign Up", COL_DARK, Color.WHITE);
        btnSubmitSignup.setPreferredSize(new Dimension(200, 50));

        GridBagConstraints rgbc = new GridBagConstraints();

        // Add Profile Canvas (Top)
        rgbc.gridx = 0; rgbc.gridy = 0;
        rgbc.weightx = 1.0; rgbc.weighty = 1.0; // Takes all available vertical space
        rgbc.fill = GridBagConstraints.BOTH;
        rightPanel.add(profileCanvas, rgbc);

        // Add Button (Bottom)
        rgbc.gridy = 1;
        rgbc.weighty = 0;
        rgbc.fill = GridBagConstraints.NONE;
        rgbc.anchor = GridBagConstraints.CENTER;
        rgbc.insets = new Insets(0, 0, 40, 0); // Padding from bottom edge
        rightPanel.add(btnSubmitSignup, rgbc);

        gbc.gridx = 1;
        gbc.weightx = 0.5;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(rightPanel, gbc);

        // Keyboard Navigation
        signNameField.addActionListener(e -> signIdField.requestFocusInWindow());
        signIdField.addActionListener(e -> signRoleField.requestFocusInWindow());
        signRoleField.addActionListener(e -> signPassField.requestFocusInWindow());
        signPassField.addActionListener(e -> btnSubmitSignup.doClick());

        return panel;
    }

    // CUSTOM COMPONENTS
    class RoundedPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int strokeWidth = 3;
            int arc = 40;
            int w = getWidth() - strokeWidth;
            int h = getHeight() - strokeWidth;

            int x = strokeWidth / 2;
            int y = strokeWidth / 2;

            g2.setColor(COL_PURPLE_BG);
            g2.fillRoundRect(x, y, w, h, arc, arc);

            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(strokeWidth));
            g2.drawRoundRect(x, y, w, h, arc, arc);
        }
    }

    // HELPER METHODS
    private JLabel createLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_LABEL);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private JTextField addLabelAndField(JPanel panel, String text) {
        panel.add(createLabel(text));
        panel.add(Box.createVerticalStrut(5));
        JTextField tf = createBeigeField();
        panel.add(tf);
        panel.add(Box.createVerticalStrut(15));
        return tf;
    }

    private JTextField createBeigeField() {
        JTextField tf = new JTextField();
        styleBeigeInput(tf);
        return tf;
    }

    private JPasswordField createBeigePasswordField() {
        JPasswordField pf = new JPasswordField();
        styleBeigeInput(pf);
        return pf;
    }

    private void styleBeigeInput(JTextField tf) {
        tf.setBackground(COL_BEIGE_INPUT);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        tf.setFont(FontUtil.montserrat(14f, Font.PLAIN, new Font("Montserrat", Font.PLAIN, 14)));
        tf.setPreferredSize(new Dimension(280, 40));
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        tf.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private JButton createBackButton() {
        JButton btn = new JButton("← Back");
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFont(FontUtil.montserrat(12f, Font.BOLD, new Font("Montserrat", Font.BOLD, 12)));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> {
            cardLayout.show(cardContainer, "LANDING");
            getRootPane().setDefaultButton(null);
        });
        return btn;
    }

    // GETTERS & LISTENERS
    public String getIdInput() { return idField.getText(); }
    public String getPassInput() { return new String(passField.getPassword()); }

    public String getSignName() { return signNameField.getText(); }
    public String getSignId() { return signIdField.getText(); }
    public String getSignRole() { return signRoleField.getText(); }
    public String getSignPass() { return new String(signPassField.getPassword()); }

    public void addLoginListener(ActionListener listener) {
        btnSubmitLogin.addActionListener(listener);
    }
    public void addSignupListener(ActionListener listener) {
        if(btnSubmitSignup != null) btnSubmitSignup.addActionListener(listener);
    }
    public void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ROUNDED BUTTON CLASS
    class RoundedButton extends JButton {
        private Color fillColor;
        private Color textColor;

        public RoundedButton(String text, Color fill, Color textCol) {
            super(text);
            this.fillColor = fill;
            this.textColor = textCol;
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setForeground(textColor);
            setFont(new Font("SansSerif", Font.BOLD, 14));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(220, 45));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
            setAlignmentX(Component.CENTER_ALIGNMENT);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (fillColor.getAlpha() == 0) {
                // Outline Style
                g2.setColor(textColor);
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 15, 15);
            } else {
                // Filled Style
                g2.setColor(fillColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
            super.paintComponent(g2);
            g2.dispose();
        }
    }
}