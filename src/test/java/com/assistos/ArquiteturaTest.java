package com.assistos;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.core.domain.JavaClass.Predicates.resideInAPackage;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.resideOutsideOfPackages;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

class ArquiteturaTest {
    @Test
    void verificaDependenciasEntreCamadas() {
        JavaClasses producao = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.assistos");
        String dominio = "com.assistos.domain..";
        String aplicacao = "com.assistos.application..";
        classes().that().resideInAPackage(dominio).should().onlyDependOnClassesThat()
                .resideInAnyPackage("java..", dominio).check(producao);
        classes().that().resideInAPackage(aplicacao).should().onlyDependOnClassesThat()
                .resideInAnyPackage("java..", dominio, aplicacao).check(producao);
        for (String adaptador : new String[]{"terminal", "web", "persistence"}) {
            String pacote = "com.assistos.adapter." + adaptador + "..";
            noClasses().that().resideInAPackage(pacote).should().dependOnClassesThat(
                    resideInAPackage("com.assistos..").and(resideOutsideOfPackages(pacote, dominio, aplicacao)))
                    .check(producao);
        }
    }
}