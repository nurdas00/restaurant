package com.example.restaurant.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class HomeApiController {

    @GetMapping("/api/menu")
    public List<Map<String, String>> getMenu() {
        return List.of(
                // ===== Завтраки =====
                Map.of("name","Омлет с сыром","description","Нежный омлет с расплавленным сыром","category","breakfast"),
                Map.of("name","Омлет с овощами","description","Омлет с болгарским перцем и зеленью","category","breakfast"),
                Map.of("name","Каша овсяная","description","Овсяная каша на молоке с медом","category","breakfast"),
                Map.of("name","Каша рисовая","description","Рисовая каша на молоке","category","breakfast"),
                Map.of("name","Сырники","description","Домашние сырники со сметаной","category","breakfast"),
                Map.of("name","Блины с медом","description","Тонкие блины с натуральным медом","category","breakfast"),

                // ===== Первые блюда =====
                Map.of("name","Лагман","description","Домашний лагман с говядиной","category","first"),
                Map.of("name","Борщ","description","Классический борщ со сметаной","category","first"),
                Map.of("name","Куриный суп","description","Легкий куриный бульон","category","first"),
                Map.of("name","Шорпо","description","Национальный суп из баранины","category","first"),
                Map.of("name","Чечевичный суп","description","Густой суп из чечевицы","category","first"),
                Map.of("name","Грибной крем-суп","description","Нежный суп из шампиньонов","category","first"),

                // ===== Вторые блюда =====
                Map.of("name","Плов","description","Узбекский плов с говядиной","category","second"),
                Map.of("name","Плов с курицей","description","Легкий плов с куриным филе","category","second"),
                Map.of("name","Шашлык из баранины","description","Шашлык на углях","category","second"),
                Map.of("name","Шашлык из курицы","description","Сочный куриный шашлык","category","second"),
                Map.of("name","Манты","description","Манты с мясом и бульоном","category","second"),
                Map.of("name","Котлеты с пюре","description","Домашние котлеты с картофельным пюре","category","second"),

                // ===== Закуски =====
                Map.of("name","Салат Цезарь","description","С курицей и соусом Цезарь","category","snacks"),
                Map.of("name","Греческий салат","description","Овощи с сыром фета","category","snacks"),
                Map.of("name","Овощная нарезка","description","Свежие сезонные овощи","category","snacks"),
                Map.of("name","Самса","description","Самса с мясной начинкой","category","snacks"),
                Map.of("name","Хачапури","description","Лепешка с сыром","category","snacks"),
                Map.of("name","Картофель фри","description","Хрустящий картофель","category","snacks"),

                // ===== Напитки =====
                Map.of("name","Чай черный","description","Классический черный чай","category","drinks"),
                Map.of("name","Чай зеленый","description","Зеленый листовой чай","category","drinks"),
                Map.of("name","Кофе эспрессо","description","Крепкий эспрессо","category","drinks"),
                Map.of("name","Капучино","description","Кофе с молочной пенкой","category","drinks"),
                Map.of("name","Айран","description","Кисломолочный напиток","category","drinks"),
                Map.of("name","Свежевыжатый сок","description","Апельсиновый или яблочный","category","drinks")
        );
    }


    @GetMapping("/api/reviews")
    public List<Map<String, String>> getReviews() {
        return List.of(
                Map.of("author", "Алина", "text", "Очень уютное место! Плов просто великолепен. Рекомендую всем."),
                Map.of("author", "Марат", "text", "Быстрое обслуживание и вкусная еда. Отличная атмосфера для встреч с друзьями."),
                Map.of("author", "Жанна", "text", "Идеальное место для семейного ужина. Дети были в восторге от десертов.")
        );
    }
}
