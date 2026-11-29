package windows;

public class MainNavigator {
    public MainNavigator() {
        showLogin();
    }

    public void showLogin() {
        new LoginWindow(this);
    }

    public void showGrades() {
        new GradesWindow();
    }

    public void setAction(String actionRoute) {
        // == compara referencias (identidad), no el contenido de los String.
        // equals() compara el texto y funciona aunque los String sean objetos distintos.
        if ("login".equals(actionRoute)) {
            showLogin();
        } else if ("grades".equals(actionRoute)) {
            showGrades();
        }
    }
}
