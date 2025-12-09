package com.example.demo.utils;

import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Utils {

    public static <T, R> void updateIfNotNull(T sourceValue, R targetObject, BiConsumer<R, T> setter) {
        if (sourceValue != null) {
            setter.accept(targetObject, sourceValue);
        }
    }

    public static <R> void updateStringIfNotNullOrEmpty(String sourceValue, R targetObject, BiConsumer<R, String> setter) {
        if (sourceValue != null && !sourceValue.isBlank()) {
            setter.accept(targetObject, sourceValue);
        }
    }

    public static <T> void updateIfNotNull(Supplier<T> getter, Consumer<T> setter) {
        Optional.ofNullable(getter.get()).ifPresent(setter);
    }
}