package dev.sanket.app.repository;

import dev.sanket.app.gen.Country;
import dev.sanket.app.gen.Currency;
import dev.sanket.app.model.CountryRecord;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CountryRepository {

    private static final Map<String, Country> countries = new HashMap<>();

    @PostConstruct
    public void initData() {
        countries.putAll(
                Map.of("India", countryMapper(new CountryRecord("India", 14000, "New Delhi", Currency.INR)),
                        "Poland", countryMapper(new CountryRecord("Poland", 250, "Warsaw", Currency.PLN)),
                        "France", countryMapper(new CountryRecord("France", 225, "Paris", Currency.EUR)),
                        "Spain", countryMapper(new CountryRecord("Spain", 225, "Madrid", Currency.EUR)),
                        "UK", countryMapper(new CountryRecord("United Kingdom", 175, "London", Currency.GBP)))
        );
    }

    public Country findCountry(String name) {
        return countries.get(name);
    }

    private Country countryMapper(CountryRecord record) {
        Country country = new Country();
        country.setName(record.name());
        country.setPopulation(record.population());
        country.setCapital(record.capital());
        country.setCurrency(record.currency());
        return country;
    }
}

