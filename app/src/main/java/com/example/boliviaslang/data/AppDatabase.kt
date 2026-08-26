package com.example.boliviaslang.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Word::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun wordDao(): WordDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "bolivia_slang_database"
                )
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                            super.onCreate(db)
                            scope.launch(Dispatchers.IO) {
                                getDatabase(context, scope).wordDao().insertAll(SampleData.words)
                            }
                        }
                    })
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

/**
 * Seed data: the Bolivian words/expressions shipped with the app.
 * Term and example sentence stay in Spanish (that's what the learner is acquiring);
 * meaning, region, category, translation and fun fact are in English.
 */
object SampleData {
    val words = listOf(
        Word(
            term = "Chala",
            meaning = "A sandal or flip-flop; casual, open-toed footwear.",
            region = "Nationwide (most common in the Altiplano)",
            category = "Object / Clothing",
            exampleSentence = "Ponte tus chalas que hace calor, vamos a la plaza.",
            exampleTranslation = "Put on your sandals, it's hot out, let's go to the square.",
            funFact = "The word comes from Quechua/Aymara and is used everywhere in Bolivia in daily speech."
        ),
        Word(
            term = "Jenecherú",
            meaning = "A traditional, affectionate nickname for the city of Santa Cruz de la Sierra.",
            region = "Santa Cruz",
            category = "Expression / Regional identity",
            exampleSentence = "Volví a Jenecherú después de tres años y todo cambió un montón.",
            exampleTranslation = "I came back to Santa Cruz after three years and everything changed a lot.",
            funFact = "Jenechero roughly means 'people who came from far away' in a local indigenous language."
        ),
        Word(
            term = "Yapa",
            meaning = "A little extra the seller throws in for free as a thank-you, common at local markets.",
            region = "Nationwide",
            category = "Custom / Commerce",
            exampleSentence = "Cómprame un kilo de tomate y no te olvides de pedir la yapa.",
            exampleTranslation = "Buy me a kilo of tomatoes and don't forget to ask for the little freebie.",
            funFact = "It's a deeply rooted Andean custom, especially common in traditional street markets."
        ),
        Word(
            term = "Cambita",
            meaning = "An affectionate, colloquial way to refer to someone from Santa Cruz (camba).",
            region = "Santa Cruz",
            category = "Expression / Demonym",
            exampleSentence = "Mi vecino es bien cambita, siempre habla con ese acento tan alegre.",
            exampleTranslation = "My neighbor is very cruceño, he always speaks with that cheerful accent.",
            funFact = "'Camba' is the informal demonym for people from Bolivia's eastern lowlands."
        ),
        Word(
            term = "Wistupiku",
            meaning = "A nickname meaning 'crooked mouth/beak' in Quechua. Today it's also the name of a well-known family tradition of salteñas and empanadas in Cochabamba.",
            region = "Cochabamba",
            category = "Nickname / Food",
            exampleSentence = "Vamos a comprar salteñas donde el Wistupiku, son las mejores de la ciudad.",
            exampleTranslation = "Let's go buy salteñas at the Wistupiku place, they're the best in town.",
            funFact = "The nickname was born with Mr. José Solíz in 1939, who started this tradition with his wife Elisa Lazarte."
        ),
        Word(
            term = "Colla",
            meaning = "A person originally from or living in western Bolivia (the Altiplano and Andean valleys: La Paz, Oruro, Potosí, Cochabamba, Chuquisaca).",
            region = "Nationwide (mostly used in the east to refer to people from the west)",
            category = "Expression / Regional identity",
            exampleSentence = "Mi papá es colla, nació en Oruro, y mi mamá es camba, de Santa Cruz.",
            exampleTranslation = "My dad is from the western highlands, born in Oruro, and my mom is from the east, from Santa Cruz.",
            funFact = "Depending on context and who says it, the term can feel like an insult or a proud identity marker."
        ),
        Word(
            term = "Camote",
            meaning = "To be in love or deeply infatuated with someone.",
            region = "Nationwide",
            category = "Expression / Love",
            exampleSentence = "Está azul de camote por esa chica, no deja de hablar de ella.",
            exampleTranslation = "He's head over heels for that girl, he won't stop talking about her.",
            funFact = "It has nothing to do with the sweet potato of the same name; here it's purely an expression of love."
        ),
        Word(
            term = "Trucho",
            meaning = "Something fake, low-quality, or a knockoff of the original.",
            region = "Nationwide",
            category = "Expression / Everyday life",
            exampleSentence = "¡Pucha! Me compré un reloj trucho en el mercado.",
            exampleTranslation = "Ugh! I bought a fake watch at the market.",
            funFact = "It's a word borrowed from Argentine slang (lunfardo) that became very common in everyday Bolivian speech."
        ),
        Word(
            term = "Alalay",
            meaning = "An interjection used to say that it's very cold.",
            region = "Nationwide (especially the Altiplano)",
            category = "Expression / Weather",
            exampleSentence = "¡Alalay! No traje chompa y está haciendo un frío tremendo.",
            exampleTranslation = "Brrr, so cold! I didn't bring a jacket and it's freezing out.",
            funFact = "It comes from Aymara/Quechua and works just like saying 'brrr!' in English."
        ),
        Word(
            term = "Sarna",
            meaning = "Used jokingly among friends as an affectionate insult to call someone annoying or a pain, with no real intention to offend.",
            region = "Nationwide",
            category = "Expression / Playful insult",
            exampleSentence = "No seas sarna, deja de molestarme con eso.",
            exampleTranslation = "Don't be such a pain, stop bugging me about that.",
            funFact = "Literally 'sarna' means scabies (a skin condition), but here it's used purely as a playful jab between friends."
        ),
        Word(
            term = "Ispi",
            meaning = "An affectionate nickname given to someone who is very short or small in build.",
            region = "La Paz / Altiplano",
            category = "Nickname",
            exampleSentence = "Ahí viene el Ispi, siempre el más bajito del equipo pero el más rápido.",
            exampleTranslation = "There goes Ispi, always the shortest guy on the team but the fastest.",
            funFact = "An ispi is actually a tiny fish from Lake Titicaca, very popular fried with potato and chuño."
        ),
        Word(
            term = "Yesca",
            meaning = "To be broke, out of money, or very short on cash.",
            region = "Santa Cruz / Eastern lowlands",
            category = "Expression / Money",
            exampleSentence = "No puedo salir este fin de semana, ando en la yesca total.",
            exampleTranslation = "I can't go out this weekend, I'm completely broke.",
            funFact = "It's a regionalism typical of eastern Bolivia, different from its use as 'tinder' (fire-starting material) elsewhere."
        ),
        Word(
            term = "Tojpi",
            meaning = "A crazy or wild person, or someone acting in a strange way.",
            region = "Cochabamba / Valleys",
            category = "Expression / Personality",
            exampleSentence = "Ese tojpi se puso a bailar solo en medio de la plaza.",
            exampleTranslation = "That crazy guy started dancing alone in the middle of the square.",
            funFact = "It belongs to a group of colorful Cochabamba nicknames and slang words, like 'wist'u picu' or 'p'ajla'."
        )
    )
}
