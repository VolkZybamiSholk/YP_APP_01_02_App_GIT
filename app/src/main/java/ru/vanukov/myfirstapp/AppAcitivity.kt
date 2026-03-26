package ru.vanukov.myfirstapp
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import ru.vanukov.myfirstapp.dto.Post
import androidx.activity.viewModels
import ru.vanukov.myfirstapp.viewmodel.PostViewModel
import ru.vanukov.myfirstapp.adapter.PostsAdapter
import android.view.View
import androidx.core.widget.addTextChangedListener
import androidx.navigation.findNavController
import ru.vanukov.myfirstapp.activity.EditPostContract
import ru.vanukov.myfirstapp.adapter.OnPostInteractionListener
import ru.vanukov.myfirstapp.R


class AppActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_app)

        // Обработка входящего интента
        handleIntent(intent)
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        if (intent?.action == Intent.ACTION_SEND && intent.type == "text/plain") {
            val text = intent.getStringExtra(Intent.EXTRA_TEXT)
            if (!text.isNullOrBlank()) {
                // Переходим к фрагменту создания поста с текстом
                val bundle = Bundle().apply {
                    putString("postContent", text)
                }
                findNavController(R.id.nav_host_fragment).navigate(
                    R.id.newPostFragment,
                    bundle
                )
            }
        }
    }
}

