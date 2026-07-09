package com.pdm0126.a00404425rankeuca20

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.pdm0126.a00404425rankeuca20.ui.navigation.OptionsRoute
import com.pdm0126.a00404425rankeuca20.ui.navigation.QuestionsRoute
import com.pdm0126.a00404425rankeuca20.ui.options.OptionsScreen
import com.pdm0126.a00404425rankeuca20.ui.questions.QuestionsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(QuestionsRoute)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<QuestionsRoute> {
                QuestionsScreen(
                    onQuestionClick = { questionId ->
                        backStack.add(OptionsRoute(questionId))
                    }
                )
            }
            entry<OptionsRoute> { route ->
                OptionsScreen(questionId = route.questionId)
            }
        }
    )
}