package com.parabank.questions;

import com.parabank.ui.CustomerlookupPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class LaRecuperacion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        boolean visible = CustomerlookupPage.RESULT_MESSAGE.resolveFor(actor).isVisible();
        if (!visible){
            return false;
        }
         String mensaje = CustomerlookupPage.RESULT_MESSAGE.resolveFor(actor).getText();
         return mensaje.contains("Error");
        //return CustomerlookupPage.RESULT_MESSAGE.resolveFor(actor).isVisible();
    }

    public static LaRecuperacion fueExitosa() {
        return new LaRecuperacion();
    }
}
