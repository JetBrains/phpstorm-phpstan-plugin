package com.jetbrains.php.tools.quality.phpstan;

import com.intellij.openapi.options.Configurable;
import com.intellij.openapi.project.Project;
import com.jetbrains.php.tools.quality.QualityToolConfigurationComboBox;
import com.jetbrains.php.tools.quality.QualityToolProjectConfigurableForm;
import com.jetbrains.php.tools.quality.QualityToolType;
import com.jetbrains.php.tools.quality.QualityToolsOptionsPanel;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.Internal
public class PhpStanConfigurable extends QualityToolProjectConfigurableForm implements Configurable.NoScroll {

  public PhpStanConfigurable(@NotNull Project project) {
    super(project);
  }

  @Override
  protected @NotNull QualityToolsOptionsPanel getQualityToolOptionPanel(@NotNull QualityToolConfigurationComboBox configurationBox,
                                                                        @NotNull Runnable validate) {
    return new PhpStanOptionsPanel(myProject, configurationBox, validate);
  }

  @Override
  public @NotNull String getId() {
    return "settings.php.quality.tools.phpstan";
  }

  @Override
  protected @NotNull QualityToolType<PhpStanConfiguration> getQualityToolType() {
    return PhpStanQualityToolType.INSTANCE;
  }
}
