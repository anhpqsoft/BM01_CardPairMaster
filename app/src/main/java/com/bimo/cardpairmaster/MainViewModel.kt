package com.bimo.cardpairmaster

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.Coil
import coil.request.ImageRequest
import com.bimo.cardpairmaster.data.model.CardData
import com.bimo.cardpairmaster.data.model.Category
import com.bimo.cardpairmaster.data.model.GameMode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    var category: String by mutableStateOf("")

    var mode: GameMode by mutableStateOf(GameMode.EASY)
    private val _cards = mutableStateListOf<CardData>()
    private val _categories = mutableStateListOf<Category>()
    val cards: SnapshotStateList<CardData> = _cards
    val categories: SnapshotStateList<Category> = _categories

    var isBlockGesture by mutableStateOf(false)
        private set

    private val _flippedCards = mutableStateListOf<CardData>()
    val flippedCards: SnapshotStateList<CardData> = _flippedCards

    init {
        loadCategories()
    }

    fun initGame(context: Context) {
        _cards.clear()
        _flippedCards.clear()
        isBlockGesture = false

        val baseCardValues = when (category) {
            "animal" -> listOf(
                R.drawable.animal_01 to "https://media.istockphoto.com/id/475728270/photo/guinea-fun.webp?b=1&s=612x612&w=0&k=20&c=6mpcbtrtWuFugLojjOqKa3sgy6SfY9L_DOKN5tuy3WY=",
                R.drawable.animal_02 to "https://media.istockphoto.com/id/523761634/photo/cute-panda-bear-climbing-in-tree.jpg?s=612x612&w=0&k=20&c=TxsmORsbuY1LpxQsc6T8fpWJo7lBwncciYhroAr8rXI=",
                R.drawable.animal_03 to "https://images.pexels.com/photos/50577/hedgehog-animal-baby-cute-50577.jpeg?cs=srgb&dl=pexels-pixabay-50577.jpg&fm=jpg",
                R.drawable.animal_04 to "https://cdn.hswstatic.com/gif/gettyimages-85120553.jpg",
                R.drawable.animal_01 to "https://via.placeholder.com/150/0000FF/FFFFFF?text=Animal5", // Placeholder for 4x4
                R.drawable.animal_02 to "https://via.placeholder.com/150/FF0000/FFFFFF?text=Animal6", // Placeholder for 4x4
                R.drawable.animal_03 to "https://via.placeholder.com/150/00FF00/FFFFFF?text=Animal7", // Placeholder for 4x4
                R.drawable.animal_04 to "https://via.placeholder.com/150/FFFF00/FFFFFF?text=Animal8", // Placeholder for 4x4
                R.drawable.animal_01 to "https://via.placeholder.com/150/FF00FF/FFFFFF?text=Animal9", // Placeholder for 6x6
                R.drawable.animal_02 to "https://via.placeholder.com/150/00FFFF/FFFFFF?text=Animal10", // Placeholder for 6x6
                R.drawable.animal_03 to "https://via.placeholder.com/150/C0C0C0/FFFFFF?text=Animal11", // Placeholder for 6x6
                R.drawable.animal_04 to "https://via.placeholder.com/150/800000/FFFFFF?text=Animal12", // Placeholder for 6x6
                R.drawable.animal_01 to "https://via.placeholder.com/150/808000/FFFFFF?text=Animal13", // Placeholder for 6x6
                R.drawable.animal_02 to "https://via.placeholder.com/150/008000/FFFFFF?text=Animal14", // Placeholder for 6x6
                R.drawable.animal_03 to "https://via.placeholder.com/150/800080/FFFFFF?text=Animal15", // Placeholder for 6x6
                R.drawable.animal_04 to "https://via.placeholder.com/150/008080/FFFFFF?text=Animal16", // Placeholder for 6x6
                R.drawable.animal_01 to "https://via.placeholder.com/150/F0F8FF/000000?text=Animal17", // Placeholder for 6x6
                R.drawable.animal_02 to "https://via.placeholder.com/150/FAEBD7/000000?text=Animal18", // Placeholder for 6x6
            ).shuffled().take(mode.numberOfPairs)

            "car" -> listOf(
                R.drawable.animal_01 to "https://www.bocadolobo.com/en/inspiration-and-ideas/wp-content/uploads/2024/12/Aston-Martin-DB11.webp",
                R.drawable.animal_02 to "https://photos.classiccars.com/cc-temp/listing/179/4172/43082989-1925-ford-model-t-thumb.jpg",
                R.drawable.animal_03 to "https://www.bentleymotors.com/content/dam/bm/websites/bmcom/bentleymotors-com/models/27my/supersports/Homepage%20Slider.jpg/_jcr_content/renditions/original.image_file.1286.643.file/Homepage%20Slider.jpg",
                R.drawable.animal_04 to "https://www.sixt.com/magazine/wp-content/uploads//sites/6/2022/04/Bugatti-Bolide-Hypercar-resize.jpg",
                R.drawable.animal_01 to "https://via.placeholder.com/150/0000FF/FFFFFF?text=Car5", // Placeholder for 4x4
                R.drawable.animal_02 to "https://via.placeholder.com/150/FF0000/FFFFFF?text=Car6", // Placeholder for 4x4
                R.drawable.animal_03 to "https://via.placeholder.com/150/00FF00/FFFFFF?text=Car7", // Placeholder for 4x4
                R.drawable.animal_04 to "https://via.placeholder.com/150/FFFF00/FFFFFF?text=Car8", // Placeholder for 4x4
                R.drawable.animal_01 to "https://via.placeholder.com/150/FF00FF/FFFFFF?text=Car9", // Placeholder for 6x6
                R.drawable.animal_02 to "https://via.placeholder.com/150/00FFFF/FFFFFF?text=Car10", // Placeholder for 6x6
                R.drawable.animal_03 to "https://via.placeholder.com/150/C0C0C0/FFFFFF?text=Car11", // Placeholder for 6x6
                R.drawable.animal_04 to "https://via.placeholder.com/150/800000/FFFFFF?text=Car12", // Placeholder for 6x6
                R.drawable.animal_01 to "https://via.placeholder.com/150/808000/FFFFFF?text=Car13", // Placeholder for 6x6
                R.drawable.animal_02 to "https://via.placeholder.com/150/008000/FFFFFF?text=Car14", // Placeholder for 6x6
                R.drawable.animal_03 to "https://via.placeholder.com/150/800080/FFFFFF?text=Car15", // Placeholder for 6x6
                R.drawable.animal_04 to "https://via.placeholder.com/150/008080/FFFFFF?text=Car16", // Placeholder for 6x6
                R.drawable.animal_01 to "https://via.placeholder.com/150/F0F8FF/000000?text=Car17", // Placeholder for 6x6
                R.drawable.animal_02 to "https://via.placeholder.com/150/FAEBD7/000000?text=Car18", // Placeholder for 6x6
            ).shuffled().take(mode.numberOfPairs)

            "moto" -> listOf(
                R.drawable.animal_01 to "https://images.unsplash.com/photo-1558981309-82092147779f?ixlib=rb-1.2.1&ixid=MnwxMjA3fDB8MHxzZWFyY2h8Mnx8bW90b3JjeWNsZXxlbnwwfHwwfHw%3D&w=1000&q=80",
                R.drawable.animal_02 to "https://media.istockphoto.com/id/1149479361/photo/motorcycle-rider-on-a-mountain-road.jpg?s=612x612&w=0&k=20&c=pQY8_B8j_C6q_Q9e_Y_L2_x_Q_P_Z_Q_R_S_T_U_V_W_X_Y_Z_A=",
                R.drawable.animal_03 to "https://hips.hearstapps.com/hmg-prod/images/2023-suzuki-gsx-r1000r-6423985d1d4d3.jpg?crop=1.00xw:0.846xh;0,0.0632xh&resize=1200:*",
                R.drawable.animal_04 to "https://cdn.pixabay.com/photo/2016/04/07/06/53/motorcycle-1313498_960_720.jpg",
                R.drawable.animal_01 to "https://via.placeholder.com/150/0000FF/FFFFFF?text=Moto5", // Placeholder for 4x4
                R.drawable.animal_02 to "https://via.placeholder.com/150/FF0000/FFFFFF?text=Moto6", // Placeholder for 4x4
                R.drawable.animal_03 to "https://via.placeholder.com/150/00FF00/FFFFFF?text=Moto7", // Placeholder for 4x4
                R.drawable.animal_04 to "https://via.placeholder.com/150/FFFF00/FFFFFF?text=Moto8", // Placeholder for 4x4
                R.drawable.animal_01 to "https://via.placeholder.com/150/FF00FF/FFFFFF?text=Moto9", // Placeholder for 6x6
                R.drawable.animal_02 to "https://via.placeholder.com/150/00FFFF/FFFFFF?text=Moto10", // Placeholder for 6x6
                R.drawable.animal_03 to "https://via.placeholder.com/150/C0C0C0/FFFFFF?text=Moto11", // Placeholder for 6x6
                R.drawable.animal_04 to "https://via.placeholder.com/150/800000/FFFFFF?text=Moto12", // Placeholder for 6x6
                R.drawable.animal_01 to "https://via.placeholder.com/150/808000/FFFFFF?text=Moto13", // Placeholder for 6x6
                R.drawable.animal_02 to "https://via.placeholder.com/150/008000/FFFFFF?text=Moto14", // Placeholder for 6x6
                R.drawable.animal_03 to "https://via.placeholder.com/150/800080/FFFFFF?text=Moto15", // Placeholder for 6x6
                R.drawable.animal_04 to "https://via.placeholder.com/150/008080/FFFFFF?text=Moto16", // Placeholder for 6x6
                R.drawable.animal_01 to "https://via.placeholder.com/150/F0F8FF/000000?text=Moto17", // Placeholder for 6x6
                R.drawable.animal_02 to "https://via.placeholder.com/150/FAEBD7/000000?text=Moto18", // Placeholder for 6x6
            ).shuffled().take(mode.numberOfPairs)

            else -> listOf(
                R.drawable.animal_01 to "https://media.istockphoto.com/id/475728270/photo/guinea-fun.webp?b=1&s=612x612&w=0&k=20&c=6mpcbtrtWuFugLojjOqKa3sgy6SfY9L_DOKN5tuy3WY=",
                R.drawable.animal_02 to "https://media.istockphoto.com/id/523761634/photo/cute-panda-bear-climbing-in-tree.jpg?s=612x612&w=0&k=20&c=TxsmORsbuY1LpxQsc6T8fpWJo7lBwncciYhroAr8rXI=",
                R.drawable.animal_03 to "https://images.pexels.com/photos/50577/hedgehog-animal-baby-cute-50577.jpeg?cs=srgb&dl=pexels-pixabay-50577.jpg&fm=jpg",
                R.drawable.animal_04 to "https://cdn.hswstatic.com/gif/gettyimages-85120553.jpg",
            ).shuffled().take(mode.numberOfPairs)
        }

        val initialCards = (baseCardValues + baseCardValues)
            .shuffled()
            .map { CardData(value = it.first, imageUrl = it.second) }
        _cards.addAll(initialCards)

        // Preload images
        viewModelScope.launch {
            initialCards.forEach { card ->
                if (card.imageUrl.isNotEmpty()) {
                    Coil.imageLoader(context).enqueue(
                        ImageRequest.Builder(context)
                            .data(card.imageUrl)
                            .build()
                    )
                }
            }
        }
    }

    fun onCardClicked(clickedCard: CardData) {
        if (clickedCard.isFaceUp || clickedCard.isMatched || _flippedCards.size == 2 || isBlockGesture) {
            return // Ignore clicks on already face-up/matched cards or when two cards are already flipped
        }

        val cardIndex = _cards.indexOfFirst { it.id == clickedCard.id }
        if (cardIndex != -1) {
            _cards[cardIndex] = clickedCard.copy(isFaceUp = true)
        }

        _flippedCards.add(_cards[cardIndex])

        if (_flippedCards.size == 2) {
            isBlockGesture = true
            viewModelScope.launch {
                delay(1000L) // Show cards for 1 second

                val first = _flippedCards[0]
                val second = _flippedCards[1]

                if (first.value == second.value) {
                    // Match found
                    val updatedCardsAfterMatch = _cards.map { card: CardData ->
                        if (card.id == first.id || card.id == second.id) {
                            card.copy(isMatched = true)
                        } else {
                            card
                        }
                    }
                    _cards.clear()
                    _cards.addAll(updatedCardsAfterMatch)
                } else {
                    // No match, flip back
                    val updatedCardsAfterNoMatch = _cards.map { card: CardData ->
                        if (card.id == first.id || card.id == second.id) {
                            card.copy(isFaceUp = false)
                        } else {
                            card
                        }
                    }
                    _cards.clear()
                    _cards.addAll(updatedCardsAfterNoMatch)
                }
                isBlockGesture = false
                _flippedCards.clear() // Reset flipped cards
            }
        }
    }

    fun loadCategories() {
        viewModelScope.launch(Dispatchers.IO) {
            delay(200L)
            _categories.clear()
            _categories.addAll(
                listOf(
                    Category(
                        titles = listOf("Animals", "Động vật"),
                        imageUrl = "https://media.istockphoto.com/id/1816640630/vector/corgi-dog-3d-vector-icon-cartoon-minimal-style.jpg?s=612x612&w=0&k=20&c=xODEmyRFjXvDEkRSFRp8u48Qz4BbtUCFBTh7lC22vIQ=",
                        label = "animal",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    ),
                    Category(
                        titles = listOf("Moto", "Xe máy"),
                        imageUrl = "https://images.wallpapersden.com/image/download/goku-motorcycle_bGVlZ2mUmZqaraWkpJRobWllrWdsbG0.jpg",
                        label = "moto",
                        bgUrl = "https://assets.newatlas.com/dims4/default/3592f1e/2147483647/strip/true/crop/1920x1080+0+0/resize/1920x1080!/format/webp/quality/90/?url=https%3A%2F%2Fnewatlas-brightspot.s3.amazonaws.com%2Fbc%2Fdb%2F419b87a0469482bce1ec3bc2f0a6%2Fdownload-1.jpg"
                    ),
                    Category(
                        titles = listOf("Car", "Ô tô"),
                        imageUrl = "https://framerusercontent.com/images/xjHXv4PDfPlpRIc5V42rfermI4.webp",
                        label = "car",
                        bgUrl = "https://masterpiecer-images.s3.yandex.net/7ceb1d5377b011eebac46a0259d7362a:upscaled"
                    ),
                    Category(
                        titles = listOf("Anime", "Truyện tranh"),
                        imageUrl = "https://www.pngplay.com/wp-content/uploads/12/Anime-Girl-Pfp-Transparent-Free-PNG.png",
                        label = "anime",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    ),
                    Category(
                        titles = listOf("Animals", "Động vật"),
                        imageUrl = "https://media.istockphoto.com/id/1816640630/vector/corgi-dog-3d-vector-icon-cartoon-minimal-style.jpg?s=612x612&w=0&k=20&c=xODEmyRFjXvDEkRSFRp8u48Qz4BbtUCFBTh7lC22vIQ=",
                        label = "animal",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    ),
                    Category(
                        titles = listOf("Moto", "Xe máy"),
                        imageUrl = "https://images.wallpapersden.com/image/download/goku-motorcycle_bGVlZ2mUmZqaraWkpJRobWllrWdsbG0.jpg",
                        label = "moto",
                        bgUrl = "https://assets.newatlas.com/dims4/default/3592f1e/2147483647/strip/true/crop/1920x1080+0+0/resize/1920x1080!/format/webp/quality/90/?url=https%3A%2F%2Fnewatlas-brightspot.s3.amazonaws.com%2Fbc%2Fdb%2F419b87a0469482bce1ec3bc2f0a6%2Fdownload-1.jpg"
                    ),
                    Category(
                        titles = listOf("Car", "Ô tô"),
                        imageUrl = "https://framerusercontent.com/images/xjHXv4PDfPlpRIc5V42rfermI4.webp",
                        label = "car",
                        bgUrl = "https://masterpiecer-images.s3.yandex.net/7ceb1d5377b011eebac46a0259d7362a:upscaled"
                    ),
                    Category(
                        titles = listOf("Anime", "Truyện tranh"),
                        imageUrl = "https://www.pngplay.com/wp-content/uploads/12/Anime-Girl-Pfp-Transparent-Free-PNG.png",
                        label = "anime",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    ),
                    Category(
                        titles = listOf("Animals", "Động vật"),
                        imageUrl = "https://media.istockphoto.com/id/1816640630/vector/corgi-dog-3d-vector-icon-cartoon-minimal-style.jpg?s=612x612&w=0&k=20&c=xODEmyRFjXvDEkRSFRp8u48Qz4BbtUCFBTh7lC22vIQ=",
                        label = "animal",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    ),
                    Category(
                        titles = listOf("Moto", "Xe máy"),
                        imageUrl = "https://images.wallpapersden.com/image/download/goku-motorcycle_bGVlZ2mUmZqaraWkpJRobWllrWdsbG0.jpg",
                        label = "moto",
                        bgUrl = "https://assets.newatlas.com/dims4/default/3592f1e/2147483647/strip/true/crop/1920x1080+0+0/resize/1920x1080!/format/webp/quality/90/?url=https%3A%2F%2Fnewatlas-brightspot.s3.amazonaws.com%2Fbc%2Fdb%2F419b87a0469482bce1ec3bc2f0a6%2Fdownload-1.jpg"
                    ),
                    Category(
                        titles = listOf("Car", "Ô tô"),
                        imageUrl = "https://framerusercontent.com/images/xjHXv4PDfPlpRIc5V42rfermI4.webp",
                        label = "car",
                        bgUrl = "https://masterpiecer-images.s3.yandex.net/7ceb1d5377b011eebac46a0259d7362a:upscaled"
                    ),
                    Category(
                        titles = listOf("Anime", "Truyện tranh"),
                        imageUrl = "https://www.pngplay.com/wp-content/uploads/12/Anime-Girl-Pfp-Transparent-Free-PNG.png",
                        label = "anime",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    ),
                    Category(
                        titles = listOf("Animals", "Động vật"),
                        imageUrl = "https://media.istockphoto.com/id/1816640630/vector/corgi-dog-3d-vector-icon-cartoon-minimal-style.jpg?s=612x612&w=0&k=20&c=xODEmyRFjXvDEkRSFRp8u48Qz4BbtUCFBTh7lC22vIQ=",
                        label = "animal",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    ),
                    Category(
                        titles = listOf("Moto", "Xe máy"),
                        imageUrl = "https://images.wallpapersden.com/image/download/goku-motorcycle_bGVlZ2mUmZqaraWkpJRobWllrWdsbG0.jpg",
                        label = "moto",
                        bgUrl = "https://assets.newatlas.com/dims4/default/3592f1e/2147483647/strip/true/crop/1920x1080+0+0/resize/1920x1080!/format/webp/quality/90/?url=https%3A%2F%2Fnewatlas-brightspot.s3.amazonaws.com%2Fbc%2Fdb%2F419b87a0469482bce1ec3bc2f0a6%2Fdownload-1.jpg"
                    ),
                    Category(
                        titles = listOf("Car", "Ô tô"),
                        imageUrl = "https://framerusercontent.com/images/xjHXv4PDfPlpRIc5V42rfermI4.webp",
                        label = "car",
                        bgUrl = "https://masterpiecer-images.s3.yandex.net/7ceb1d5377b011eebac46a0259d7362a:upscaled"
                    ),
                    Category(
                        titles = listOf("Anime", "Truyện tranh"),
                        imageUrl = "https://www.pngplay.com/wp-content/uploads/12/Anime-Girl-Pfp-Transparent-Free-PNG.png",
                        label = "anime",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    ),
                    Category(
                        titles = listOf("Animals", "Động vật"),
                        imageUrl = "https://media.istockphoto.com/id/1816640630/vector/corgi-dog-3d-vector-icon-cartoon-minimal-style.jpg?s=612x612&w=0&k=20&c=xODEmyRFjXvDEkRSFRp8u48Qz4BbtUCFBTh7lC22vIQ=",
                        label = "animal",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    ),
                    Category(
                        titles = listOf("Moto", "Xe máy"),
                        imageUrl = "https://images.wallpapersden.com/image/download/goku-motorcycle_bGVlZ2mUmZqaraWkpJRobWllrWdsbG0.jpg",
                        label = "moto",
                        bgUrl = "https://assets.newatlas.com/dims4/default/3592f1e/2147483647/strip/true/crop/1920x1080+0+0/resize/1920x1080!/format/webp/quality/90/?url=https%3A%2F%2Fnewatlas-brightspot.s3.amazonaws.com%2Fbc%2Fdb%2F419b87a0469482bce1ec3bc2f0a6%2Fdownload-1.jpg"
                    ),
                    Category(
                        titles = listOf("Car", "Ô tô"),
                        imageUrl = "https://framerusercontent.com/images/xjHXv4PDfPlpRIc5V42rfermI4.webp",
                        label = "car",
                        bgUrl = "https://masterpiecer-images.s3.yandex.net/7ceb1d5377b011eebac46a0259d7362a:upscaled"
                    ),
                    Category(
                        titles = listOf("Anime", "Truyện tranh"),
                        imageUrl = "https://www.pngplay.com/wp-content/uploads/12/Anime-Girl-Pfp-Transparent-Free-PNG.png",
                        label = "anime",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    ),
                    Category(
                        titles = listOf("Animals", "Động vật"),
                        imageUrl = "https://media.istockphoto.com/id/1816640630/vector/corgi-dog-3d-vector-icon-cartoon-minimal-style.jpg?s=612x612&w=0&k=20&c=xODEmyRFjXvDEkRSFRp8u48Qz4BbtUCFBTh7lC22vIQ=",
                        label = "animal",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    ),
                    Category(
                        titles = listOf("Moto", "Xe máy"),
                        imageUrl = "https://images.wallpapersden.com/image/download/goku-motorcycle_bGVlZ2mUmZqaraWkpJRobWllrWdsbG0.jpg",
                        label = "moto",
                        bgUrl = "https://assets.newatlas.com/dims4/default/3592f1e/2147483647/strip/true/crop/1920x1080+0+0/resize/1920x1080!/format/webp/quality/90/?url=https%3A%2F%2Fnewatlas-brightspot.s3.amazonaws.com%2Fbc%2Fdb%2F419b87a0469482bce1ec3bc2f0a6%2Fdownload-1.jpg"
                    ),
                    Category(
                        titles = listOf("Car", "Ô tô"),
                        imageUrl = "https://framerusercontent.com/images/xjHXv4PDfPlpRIc5V42rfermI4.webp",
                        label = "car",
                        bgUrl = "https://masterpiecer-images.s3.yandex.net/7ceb1d5377b011eebac46a0259d7362a:upscaled"
                    ),
                    Category(
                        titles = listOf("Anime", "Truyện tranh"),
                        imageUrl = "https://www.pngplay.com/wp-content/uploads/12/Anime-Girl-Pfp-Transparent-Free-PNG.png",
                        label = "anime",
                        bgUrl = "https://as2.ftcdn.net/jpg/05/69/03/29/1000_F_569032990_LADDdELe7xIoMyxT24JzXrXyHuYfZGhm.jpg"
                    )
                )
            )
        }
    }
}
