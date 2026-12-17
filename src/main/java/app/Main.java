package app;

import javax.swing.JFrame;

/**
 * Starts Sweater Weather: builds every screen with AppBuilder and opens the window.
 */
public class Main {
  /**
   * Launches the Sweater Weather application.
   *
   * @param args the command-line arguments
   */
  public static void main(String[] args) {
    AppBuilder appBuilder = new AppBuilder();

    JFrame application = appBuilder
        .addWelcomeView()
        .addSignUpView()
        .addSignUpUseCase()
        .addLoginView()
        .addLoginUseCase()
        .addProfileView()
        .addProfileUseCase()
        .addAddClothingView()
        .addAddClothingUseCase()
        .addQuestionnaireView()
        .addGeneratedOutfitResultsView()
        .addAlgorithmUseCase()
        .addSaveOutfitView()
        .addViewClosetView()
        .build();
    application.setLocationRelativeTo(null);
    application.setVisible(true);

  }
}
