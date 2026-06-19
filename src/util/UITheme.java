package util;

import java.awt.*;

/**
 * UITheme — Central styling constants for QuizMaster Pro.
 * Modular design: change colors/fonts here, updates everywhere.
 */
public class UITheme {

    // ── Colors ──────────────────────────────────────────────
    public static final Color BG_DARK        = new Color(15, 20, 40);      // Deep navy
    public static final Color BG_CARD        = new Color(25, 32, 60);      // Card bg
    public static final Color BG_CARD_HOVER  = new Color(35, 45, 80);      // Hover
    public static final Color ACCENT_BLUE    = new Color(99, 149, 255);    // Primary blue
    public static final Color ACCENT_PURPLE  = new Color(150, 100, 255);   // Purple
    public static final Color ACCENT_GREEN   = new Color(80, 220, 160);    // Success
    public static final Color ACCENT_RED     = new Color(255, 90, 100);    // Error
    public static final Color ACCENT_YELLOW  = new Color(255, 200, 60);    // Warning
    public static final Color TEXT_PRIMARY   = new Color(230, 235, 255);   // White-ish
    public static final Color TEXT_SECONDARY = new Color(140, 155, 200);   // Muted
    public static final Color BORDER_COLOR   = new Color(50, 65, 110);     // Subtle border
    public static final Color OPTION_DEFAULT = new Color(30, 40, 70);      // Option bg
    public static final Color OPTION_CORRECT = new Color(20, 80, 55);      // Correct green
    public static final Color OPTION_WRONG   = new Color(80, 20, 30);      // Wrong red
    public static final Color OPTION_SELECTED= new Color(40, 60, 120);     // Selected

    // ── Fonts ───────────────────────────────────────────────
    public static final Font FONT_TITLE    = new Font("Segoe UI", Font.BOLD, 32);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.PLAIN, 16);
    public static final Font FONT_HEADING  = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_BODY     = new Font("Segoe UI", Font.PLAIN, 15);
    public static final Font FONT_BUTTON   = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_SMALL    = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_QUESTION = new Font("Segoe UI", Font.BOLD, 17);
    public static final Font FONT_OPTION   = new Font("Segoe UI", Font.PLAIN, 15);

    // ── Dimensions ──────────────────────────────────────────
    public static final int WINDOW_WIDTH  = 820;
    public static final int WINDOW_HEIGHT = 620;
    public static final int CORNER_RADIUS = 16;

    // ── Utility: Gradient Paint ──────────────────────────────
    public static GradientPaint getHeaderGradient(int width) {
        return new GradientPaint(0, 0, ACCENT_BLUE, width, 0, ACCENT_PURPLE);
    }
}
