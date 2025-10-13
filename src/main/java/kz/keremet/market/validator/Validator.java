package kz.keremet.market.validator;

public interface Validator<T> {
    void validate(T object);
}
