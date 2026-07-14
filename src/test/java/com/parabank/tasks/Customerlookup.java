package com.parabank.tasks;

import com.parabank.ui.CustomerlookupPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.annotations.Step;


import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/*
 * Task: Completa el formulario de "Forgot login info?" para recuperar el username/password
 *
    * Este Task se puede reutilizar para probar tanto la recuperación de username como de password
 */
public class Customerlookup implements Task {


    // Datos fijos del perfil — solo username/password son únicos por ejecución
    private static final String FIRST_NAME    = "Test";
    private static final String LAST_NAME     = "Automation";
    private static final String ADDRESS       = "123 Test Street";
    private static final String CITY          = "Springfield";
    private static final String STATE         = "IL";
    private static final String ZIP_CODE      = "62701";
    private static final String SSN           = "123-45-6789";


    @Override
    @Step("{0} Completa el formulario de recuperación de login info en ParaBank")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(

                Enter.theValue(FIRST_NAME).into(CustomerlookupPage.FIRST_NAME),
                Enter.theValue(LAST_NAME).into(CustomerlookupPage.LAST_NAME),
                Enter.theValue(ADDRESS).into(CustomerlookupPage.ADDRESS),
                Enter.theValue(CITY).into(CustomerlookupPage.CITY),
                Enter.theValue(STATE).into(CustomerlookupPage.STATE),
                Enter.theValue(ZIP_CODE).into(CustomerlookupPage.ZIP_CODE),
                Enter.theValue(SSN).into(CustomerlookupPage.SSN),

                Click.on(CustomerlookupPage.FIND_BUTTON),
                WaitUntil.the(CustomerlookupPage.SUCCESS_HEADER, isVisible()).forNoMoreThan(10).seconds()
        );
    }
    public static Customerlookup datoPersonales() {
        return new Customerlookup();
    }
}
