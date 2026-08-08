package mekanism

import org.gradle.api.Project
import org.gradle.api.tasks.SourceSet
import org.gradle.language.jvm.tasks.ProcessResources

import javax.inject.Inject

abstract class MekanismExtension {
    @Inject MekanismExtension() {}
    
    @Inject protected abstract Project getProject()
    
    void inherit(SourceSet target, SourceSet source) {
        // The target inherits runtime/compile deps from the source, and has a compile dep on the source
        project.configurations.named(target.runtimeClasspathConfigurationName) {
            it.extendsFrom(project.configurations.named(source.runtimeClasspathConfigurationName))
        }
        project.configurations.named(target.compileClasspathConfigurationName) {
            it.extendsFrom(project.configurations.named(source.compileClasspathConfigurationName))
        }
        project.configurations.named(target.annotationProcessorConfigurationName) {
            it.extendsFrom(project.configurations.named(source.annotationProcessorConfigurationName))
        }
        project.dependencies.add(target.compileOnlyConfigurationName, source.output)
    }

    void integrate(SourceSet target, SourceSet source) {
        // This integrates source into the target source set
        // E.g., integrations into their host, or api into main
        // The target inherits class output, runtime classpath, and (optionally) compile classpath
        inherit(target, source)
        
        // TODO: *hmm*, IJ may not like this, lol
        //  (will change if needed)
        target.output.classesDirs.from(source.output.classesDirs)
        project.tasks.named(target.processResourcesTaskName, ProcessResources) {
            final sourceTask = project.tasks.named(source.processResourcesTaskName, ProcessResources)
            it.dependsOn(sourceTask)
            it.from(project.fileTree(sourceTask.flatMap { it.destinationDir })) {}
        }
    }
}
