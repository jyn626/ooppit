public class Main {
    public static void main(String[] args) {
        UiUtil.installLookAndFeel();
        // Launch the login window first. After login, only the selected role window is shown.
        LoginFrame.main(args);
    }
}
