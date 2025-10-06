package kz.keremet.market.model.discount;

public enum DiscountType {
    PERCENT,        // процентная (напр. -10%)
    FIXED,          // фиксированная сумма (-500 тг)
    TIERED,         // объемная (зависит от количества)
    PROMO_CODE,     // по промокоду
    BUNDLE          // комплект (при покупке N товаров скидка)
}
