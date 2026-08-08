package mekanism

import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property

abstract class MekanismModulesExtension {
    abstract ListProperty<String> getSecondaryModules()
    abstract ListProperty<String> getExtraTypes()
    abstract Property<Boolean> getExcludeDisabled()
    abstract MapProperty<String, IntegrationSettings> getIntegrations()
}
