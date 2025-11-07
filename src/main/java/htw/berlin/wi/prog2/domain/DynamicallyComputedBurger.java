package htw.berlin.wi.prog2.domain;

import htw.berlin.wi.prog2.domain.Ingredient;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/*
  DynamicallyComputedBurger speichert eine defensive Kopie der Ingredient-Liste.
  Preis, Kalorien und Namen werden erst bei Aufruf der jeweiligen Getter berechnet.
*/
public class DynamicallyComputedBurger implements Burger {

    // defensive Kopie, damit externe Änderungen die interne Liste nicht beeinflussen
    private final List<Ingredient> ingredients;

    public DynamicallyComputedBurger(List<Ingredient> ingredients) {
        this.ingredients = new ArrayList<>(Objects.requireNonNull(ingredients, "ingredients must not be null"));
    }

    @Override
    public double calculatePrice() {
        // Preis bei Bedarf berechnen (Summierung der Ingredient-Preise)
        return ingredients.stream()
                .mapToDouble(Ingredient::getPrice)
                .sum();
    }

    @Override
    public int calculateCalories() {
        // Kalorien bei Bedarf berechnen (Summierung der Ingredient-Kalorien)
        return ingredients.stream()
                .mapToInt(Ingredient::getCalories)
                .sum();
    }

    @Override
    public List<String> getIngredientNames() {
        // Namen bei Bedarf zusammenstellen und als unveränderliche Liste zurückgeben
        return ingredients.stream()
                .map(Ingredient::getName)
                .collect(Collectors.toUnmodifiableList());
    }
}