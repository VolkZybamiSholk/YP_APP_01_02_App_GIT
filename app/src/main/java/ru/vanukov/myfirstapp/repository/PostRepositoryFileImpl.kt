package ru.vanukov.myfirstapp.repository

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import ru.vanukov.myfirstapp.dto.Post
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class PostRepositoryFileImpl(
    private val context: Context
) : PostRepository {

    private val gson = Gson()
    private val filename = "posts.json"

    // Тип для десериализации списка постов
    private val type = object : TypeToken<List<Post>>() {}.type

    // Счетчик для генерации ID
    private var nextId = 1L

    // Текущий пользователь
    private val currentUserId = 1L
    private val currentUserName = "Я"

    // Данные в памяти
    private var posts = emptyList<Post>()
    private val _data = MutableLiveData(posts)

    init {
        // При создании репозитория пытаемся загрузить данные из файла
        loadData()
    }

    override fun getAll(): LiveData<List<Post>> = _data

    override fun likeById(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(
                    likedByMe = !post.likedByMe,
                    likes = if (post.likedByMe) post.likes - 1 else post.likes + 1
                )
            } else {
                post
            }
        }
        _data.value = posts
        saveData()
    }

    override fun shareById(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(shares = post.shares + 1)
            } else {
                post
            }
        }
        _data.value = posts
        saveData()
    }

    override fun increaseViews(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(views = post.views + 1)
            } else {
                post
            }
        }
        _data.value = posts
        saveData()
    }

    override fun save(post: Post): Post {
        Log.d("PostRepository", "Save called with id=${post.id}")
        posts = if (post.id == 0L) {
            // Создание нового поста
            val newPost = post.copy(
                id = generateNextId(),
                author = currentUserName,
                authorId = currentUserId,
                published = formatDate(Date()),
                likedByMe = false,
                likes = 0,
                shares = 0,
                views = 0
            )
            listOf(newPost) + posts
        } else {
            // Обновление существующего поста
            posts.map { existingPost ->
                if (existingPost.id == post.id) {
                    existingPost.copy(content = post.content)
                } else {
                    existingPost
                }
            }
        }
        _data.value = posts
        saveData()
        return TODO("Provide the return value")
    }

    override fun removeById(id: Long) {
        posts = posts.filter { it.id != id }
        _data.value = posts
        saveData()
    }


    //Загрузка данных из файла

    private fun loadData() {
        val file = getPostsFile()
        if (!file.exists()) {
            // Если файла нет, создаем начальные данные
            createInitialData()
            saveData()
            return
        }

        try {
            context.openFileInput(filename).bufferedReader().use { reader ->
                val loadedPosts: List<Post> = gson.fromJson(reader, type)
                if (loadedPosts.isNotEmpty()) {
                    posts = loadedPosts
                    // Вычисляем следующий ID на основе максимального существующего
                    nextId = (posts.maxOfOrNull { it.id } ?: 0) + 1
                    _data.value = posts
                } else {
                    createInitialData()
                    saveData()
                }
            }
        } catch (e: Exception) {
            // В случае ошибки создаем начальные данные
            e.printStackTrace()
            createInitialData()
            saveData()
        }
    }


    //Сохранение данных в файл

    private fun saveData() {
        try {
            context.openFileOutput(filename, Context.MODE_PRIVATE).bufferedWriter().use { writer ->
                gson.toJson(posts, writer)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    //Получение файла для хранения постов

    private fun getPostsFile(): File = context.filesDir.resolve(filename)


    //Создание начальных данных при первом запуске

    private fun createInitialData() {
        posts = listOf(
            Post(
                id = generateNextId(),
                author = "Уютное убежище",
                authorId = 2,
                content = "Иногда самое лучшее место в мире находится между страниц любимой книги. Дождь за окном, плед, горячий чай и история, которая не отпускает до глубокой ночи.\\nА какая книга согревает вас этой осенью? Делитесь в комментариях!",
                published = "21 мая в 18:36",
                likedByMe = false,
                likes = 999,
                shares = 25,
                views = 5700,
                video = null
            ),
            Post(
                id = generateNextId(),
                author = "Уютное убежище",
                authorId = 3,
                content = "Вышла новая книга! Наконец то дождались продолжения Гарри Потера", published = "22 мая в 10:15",
                likedByMe = false,
                likes = 342,
                shares = 89,
                views = 2300,
                video = null
            ),
            Post(
                id = generateNextId(),
                author = "Уютное убежище",
                authorId = 4,
                content = "Скоро начнётся распродажа книг на нашем сайт, успейте купить по скидке книги.",  published = "23 мая в 09:42",
                likedByMe = false,
                likes = 1250,
                shares = 420,
                views = 8900,
                video = null
            ),
            Post(
                id = generateNextId(),
                author = "Уютное убежище",
                authorId = 5,
                content = "Анонсированы новые книги для заказа на нашем сайте. От наших авторов.",
                published = "20 мая в 20:00",
                likedByMe = false,
                likes = 5678,
                shares = 1234,
                views = 45000,
                video = null
            ),
            Post(
                id=generateNextId(),
                author="Книжный червь",
                authorId=6,
                content="🍂 Осень — время уютных вечеров с книгой. Моя последняя находка: «Там, где раки поют» Делии Оуэнс. Невероятная атмосфера, природа и глубокая история. А вы уже выбрали книгу для долгих осенних вечеров? #книгиосень #читаемвместе",
                published="24 мая в 14:20",
                likedByMe=false,
                likes=432,
                shares=56,
                views=3450,
                video = null
            ),
            Post(
                id=generateNextId(),
                author="Литературный уголок",
                authorId=7,
                content="📚 Внимание, книгоманы! С 1 июня стартует «Большая книжная распродажа». Скидки до 70% на бестселлеры и новинки. Успейте пополнить домашнюю библиотеку! Подробности по ссылке в профиле.",
                published="24 мая в 11:05",
                likedByMe=false,
                likes=2180,
                shares=789,
                views=12400,
                video = null
            ),
            Post(
                id=generateNextId(),
                author="Читательский дневник",
                authorId=8,
                content="«Книги — это уникальная магия, которая переносит нас в другие миры, не выходя из комнаты». Согласны? Какая книга стала для вас порталом в новую вселенную? Делитесь в комментариях!",
                published="25 мая в 09:30",
                likedByMe=false,
                likes=897,
                shares=124,
                views=6700,
                video = null
            ),
            Post(
                id=generateNextId(),
                author="Booklover",
                authorId=9,
                content="✨ Горячие новинки фэнтези этой осени! Собрали для вас подборку из 5 книг, которые уже в продаже. Магия, драконы, эпичные битвы — выбирайте своё приключение. Ссылка на подборку в сторис.",
                published="25 мая в 17:45",
                likedByMe=false,
                likes=1540,
                shares=320,
                views=10200,
                video = null
            ),
            Post(
                id=generateNextId(),
                author="Страницы историй",
                authorId=10,
                content="📖 Знаете ли вы, что 20 минут чтения в день снижают уровень стресса на 68%? Это проверенный факт. А ещё книги развивают эмпатию и расширяют кругозор. Читаете ли вы каждый день?",
                published="26 мая в 12:15",
                likedByMe=false,
                likes=3120,
                shares=567,
                views=24500,
                video = "https://yandex.ru/video/preview/16847720817787755115"
            ),
            Post(
                id=generateNextId(),
                author="Книжный блогер",
                authorId=11,
                content="🎁 Конкурс! Подпишись на нас, отметь троих друзей в комментариях и получи шанс выиграть набор из трёх книг-бестселлеров. Итоги подведём 30 мая. Удачи!",
                published="26 мая в 19:00",
                likedByMe=false,
                likes=4567,
                shares=1234,
                views=31800,
                video = "https://www.youtube.com/watch?v=WhWc3b3KhnY"
            )
        )
        _data.value = posts
    }


    //Генерация следующего ID

    private fun generateNextId(): Long = nextId++


    //Форматирование даты

    private fun formatDate(date: Date): String {
        val format = SimpleDateFormat("d MMM в HH:mm", Locale("ru"))
        return format.format(date)
    }
}
