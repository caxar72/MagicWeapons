MagicWeapons — запрет обычной атаки с Зельемётом

Что делает:
- Если Зельемёт находится в основной или второй руке, обычная атака по существам отменяется.
- ПКМ по-прежнему используется для выстрела.

Установка:
1. Скопируй PlayerEntityMixin.java в
   src/main/java/ru/magicweapons/mixin/PlayerEntityMixin.java
2. Проверь, что src/main/resources/magicweapons.mixins.json содержит
   "PlayerEntityMixin" в массиве "mixins".
3. Пересобери мод командой gradle build.

Важно: в текущем исходнике репозитория caxar72/MagicWeapons такой Mixin уже присутствует.
Этот архив содержит отдельный файл-патч, а не полный исходный проект и не готовый JAR.
Сборка здесь не запускалась.
