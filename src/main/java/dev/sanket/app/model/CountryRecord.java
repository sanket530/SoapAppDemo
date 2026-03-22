package dev.sanket.app.model;

import dev.sanket.app.gen.Currency;

public record CountryRecord(String name, int population, String capital, Currency currency) {
}
