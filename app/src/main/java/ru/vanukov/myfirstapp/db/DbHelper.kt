package ru.vanukov.myfirstapp.db

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import ru.vanukov.myfirstapp.db.PostContract.Columns

class DbHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "myfirstapp.db"
        private const val DATABASE_VERSION = 1

        // SQL для создания таблицы
        private val SQL_CREATE_POSTS =
            "CREATE TABLE ${PostContract.TABLE_NAME} (" +
                    "${Columns._ID} INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "${Columns.AUTHOR} TEXT NOT NULL," +
                    "${Columns.AUTHOR_ID} INTEGER NOT NULL," +
                    "${Columns.CONTENT} TEXT NOT NULL," +
                    "${Columns.PUBLISHED} TEXT NOT NULL," +
                    "${Columns.LIKED_BY_ME} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.LIKES} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.SHARES} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.VIEWS} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.VIDEO} TEXT" +
                    ")"
    }

    override fun onCreate(db: SQLiteDatabase) {
        // Создаем таблицу при первом запуске
        db.execSQL(SQL_CREATE_POSTS)

        // Здесь можно добавить начальные данные
        insertInitialData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // При обновлении версии удаляем старую таблицу и создаем новую
        // В реальном проекте здесь должна быть миграция данных
        db.execSQL("DROP TABLE IF EXISTS ${PostContract.TABLE_NAME}")
        onCreate(db)
    }

    private fun insertInitialData(db: SQLiteDatabase) {
        // Вставляем начальные посты для демонстрации
        // Пост 1: "Уютное убежище" (id = 2)
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Уютное убежище")
            put(Columns.AUTHOR_ID, 2)
            put(Columns.CONTENT, "Иногда самое лучшее место в мире находится между страниц любимой книги. Дождь за окном, плед, горячий чай и история, которая не отпускает до глубокой ночи.\nА какая книга согревает вас этой осенью? Делитесь в комментариях!")
            put(Columns.PUBLISHED, "21 мая в 18:36")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 999)
            put(Columns.SHARES, 25)
            put(Columns.VIEWS, 5700)
            putNull(Columns.VIDEO)
            db.insert(PostContract.TABLE_NAME, null, this)
        }

// Пост 2: "Уютное убежище" (id = 3)
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Уютное убежище")
            put(Columns.AUTHOR_ID, 3)
            put(Columns.CONTENT, "Вышла новая книга! Наконец то дождались продолжения Гарри Потера")
            put(Columns.PUBLISHED, "22 мая в 10:15")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 342)
            put(Columns.SHARES, 89)
            put(Columns.VIEWS, 2300)
            putNull(Columns.VIDEO)
            db.insert(PostContract.TABLE_NAME, null, this)
        }

// Пост 3: "Уютное убежище" (id = 4)
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Уютное убежище")
            put(Columns.AUTHOR_ID, 4)
            put(Columns.CONTENT, "Скоро начнётся распродажа книг на нашем сайт, успейте купить по скидке книги.")
            put(Columns.PUBLISHED, "23 мая в 09:42")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 1250)
            put(Columns.SHARES, 420)
            put(Columns.VIEWS, 8900)
            putNull(Columns.VIDEO)
            db.insert(PostContract.TABLE_NAME, null, this)
        }

// Пост 4: "Уютное убежище" (id = 5)
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Уютное убежище")
            put(Columns.AUTHOR_ID, 5)
            put(Columns.CONTENT, "Анонсированы новые книги для заказа на нашем сайте. От наших авторов.")
            put(Columns.PUBLISHED, "20 мая в 20:00")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 5678)
            put(Columns.SHARES, 1234)
            put(Columns.VIEWS, 45000)
            putNull(Columns.VIDEO)
            db.insert(PostContract.TABLE_NAME, null, this)
        }

// Пост 5: "Книжный червь" (id = 6)
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Книжный червь")
            put(Columns.AUTHOR_ID, 6)
            put(Columns.CONTENT, "🍂 Осень — время уютных вечеров с книгой. Моя последняя находка: «Там, где раки поют» Делии Оуэнс. Невероятная атмосфера, природа и глубокая история. А вы уже выбрали книгу для долгих осенних вечеров? #книгиосень #читаемвместе")
            put(Columns.PUBLISHED, "24 мая в 14:20")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 432)
            put(Columns.SHARES, 56)
            put(Columns.VIEWS, 3450)
            putNull(Columns.VIDEO)
            db.insert(PostContract.TABLE_NAME, null, this)
        }

// Пост 6: "Литературный уголок" (id = 7)
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Литературный уголок")
            put(Columns.AUTHOR_ID, 7)
            put(Columns.CONTENT, "📚 Внимание, книгоманы! С 1 июня стартует «Большая книжная распродажа». Скидки до 70% на бестселлеры и новинки. Успейте пополнить домашнюю библиотеку! Подробности по ссылке в профиле.")
            put(Columns.PUBLISHED, "24 мая в 11:05")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 2180)
            put(Columns.SHARES, 789)
            put(Columns.VIEWS, 12400)
            putNull(Columns.VIDEO)
            db.insert(PostContract.TABLE_NAME, null, this)
        }

// Пост 7: "Читательский дневник" (id = 8)
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Читательский дневник")
            put(Columns.AUTHOR_ID, 8)
            put(Columns.CONTENT, "«Книги — это уникальная магия, которая переносит нас в другие миры, не выходя из комнаты». Согласны? Какая книга стала для вас порталом в новую вселенную? Делитесь в комментариях!")
            put(Columns.PUBLISHED, "25 мая в 09:30")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 897)
            put(Columns.SHARES, 124)
            put(Columns.VIEWS, 6700)
            putNull(Columns.VIDEO)
            db.insert(PostContract.TABLE_NAME, null, this)
        }

// Пост 8: "Booklover" (id = 9)
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Booklover")
            put(Columns.AUTHOR_ID, 9)
            put(Columns.CONTENT, "✨ Горячие новинки фэнтези этой осени! Собрали для вас подборку из 5 книг, которые уже в продаже. Магия, драконы, эпичные битвы — выбирайте своё приключение. Ссылка на подборку в сторис.")
            put(Columns.PUBLISHED, "25 мая в 17:45")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 1540)
            put(Columns.SHARES, 320)
            put(Columns.VIEWS, 10200)
            putNull(Columns.VIDEO)
            db.insert(PostContract.TABLE_NAME, null, this)
        }

// Пост 9: "Страницы историй" (id = 10) — с видео
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Страницы историй")
            put(Columns.AUTHOR_ID, 10)
            put(Columns.CONTENT, "📖 Знаете ли вы, что 20 минут чтения в день снижают уровень стресса на 68%? Это проверенный факт. А ещё книги развивают эмпатию и расширяют кругозор. Читаете ли вы каждый день?")
            put(Columns.PUBLISHED, "26 мая в 12:15")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 3120)
            put(Columns.SHARES, 567)
            put(Columns.VIEWS, 24500)
            put(Columns.VIDEO, "https://yandex.ru/video/preview/16847720817787755115")
            db.insert(PostContract.TABLE_NAME, null, this)
        }

// Пост 10: "Книжный блогер" (id = 11) — с видео
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Книжный блогер")
            put(Columns.AUTHOR_ID, 11)
            put(Columns.CONTENT, "🎁 Конкурс! Подпишись на нас, отметь троих друзей в комментариях и получи шанс выиграть набор из трёх книг-бестселлеров. Итоги подведём 30 мая. Удачи!")
            put(Columns.PUBLISHED, "26 мая в 19:00")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 4567)
            put(Columns.SHARES, 1234)
            put(Columns.VIEWS, 31800)
            put(Columns.VIDEO, "https://www.youtube.com/watch?v=WhWc3b3KhnY")
            db.insert(PostContract.TABLE_NAME, null, this)
        }
    }
}
