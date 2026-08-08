package mekanism

import org.gradle.api.Plugin
import org.gradle.api.Project

class BuildConventionPlugin implements Plugin<Project> {
    @Override
    void apply(Project target) {
        // The primary purpose of this plugin is mostly to get build-logic onto the classpath
        // But you could migrate conventional configuration into it too

        target.pluginManager.apply('org.ajoberstar.grgit.service')
        target.extensions.create('mekanismModules', MekanismModulesExtension)
        target.extensions.create('mekanism', MekanismExtension)
    }
}
