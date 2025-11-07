package htw.berlin.wi.prog2.service;


import htw.berlin.wi.prog2.domain.Ingredient;
import htw.berlin.wi.prog2.domain.DynamicallyComputedBurger;
import htw.berlin.wi.prog2.domain.PrecomputedBurger;
import htw.berlin.wi.prog2.domain.Burger;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/*
  BurgerBuilder sammelt Zutaten und baut entweder einen Precomputed- oder
  DynamicallyComputed-Burger. Mindestanforderung: mindestens 2 Zutaten.
*/
public class BurgerBuilder {

    // interne Liste der Zutaten (wird im Builder verwaltet)
    private final List<Ingredient> ingredients = new ArrayList<>();

    // add fügt eine Zutat hinzu und gibt den Builder zurück (Fluent Interface)
    public BurgerBuilder add(Ingredient ingredient) {
        // Annahme: keine null Zutaten
        ingredients.add(Objects.requireNonNull(ingredient, "ingredient must not be null"));
        return this;
    }

    // Erzeugt einen PrecomputedBurger: überprüft Anzahl Zutaten, berechnet einmalig alles
    public Burger buildPrecomputed() {
        if (ingredients.size() < 2) {
            // weniger als 2 -> Standard IllegalArgumentException werfen
            throw new IllegalBurgerException("A burger needs at least two ingredients");
        }
        double totalPrice = ingredients.stream().mapToDouble(Ingredient::getPrice).sum();
        int totalCalories = ingredients.stream().mapToInt(Ingredient::getCalories).sum();
        List<String> names = ingredients.stream().map(Ingredient::getName).collect(Collectors.toUnmodifiableList());
        // Erzeuge PrecomputedBurger aus Snapshot, danach internen Zustand zurücksetzen
        Burger burger = new PrecomputedBurger(totalPrice, totalCalories, names);
        ingredients.clear();
        return burger;
    }

    // Erzeugt einen DynamicallyComputedBurger: überprüft Anzahl Zutaten und übergibt eine defensive Kopie
    public Burger buildDynamically() {
        if (ingredients.size() < 2) {
            throw new IllegalBurgerException("A burger needs at least two ingredients");
        }
        // defensive Kopie der Ingredient-Objekte übergeben, danach internen Zustand leeren
        List<Ingredient> snapshot = new ArrayList<>(ingredients);
        Burger burger = new DynamicallyComputedBurger(snapshot);
        ingredients.clear();
        return burger;
    }
}