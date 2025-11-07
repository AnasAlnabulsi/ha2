package htw.berlin.wi.prog2.domain;

import java.util.List;
import java.util.Objects;

/*
  PrecomputedBurger ist immutable:
  - Der Gesamtpreis, die Gesamtkalorien und die Liste der Zutaten-Namen
    werden einmal im Konstruktor übergeben und gespeichert.
  - Getter geben die gespeicherten Werte zurück.
*/
public class PrecomputedBurger implements Burger {

    private final double totalPrice;
    private final int totalCalories;
    private final List<String> ingredientNames;

    public PrecomputedBurger(double totalPrice, int totalCalories, List<String> ingredientNames) {
        // Eingaben prüfen und defensive Kopie / Unveränderlichkeit sicherstellen
        this.totalPrice = totalPrice;
        this.totalCalories = totalCalories;
        this.ingredientNames = List.copyOf(Objects.requireNonNull(ingredientNames, "ingredientNames must not be null"));
    }

    @Override
    public double calculatePrice() {
        // Preis wurde bereits vorab berechnet
        return totalPrice;
    }

    @Override
    public int calculateCalories() {
        // Kalorien wurden bereits vorab berechnet
        return totalCalories;
    }

    @Override
    public List<String> getIngredientNames() {
        // Unveränderliche Liste der Namen zurückgeben
        return ingredientNames;
    }
}