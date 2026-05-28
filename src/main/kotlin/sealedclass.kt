
sealed class Couple {
    object Male : Couple()
    object Female : Couple()
}
//রিকশাওয়ালা একজনকে তুললো, আরেকজনকে ফেলে দিলো।
// তখন পাশের পথচারী(কম্পাইলার) এসে বলে:
//এই ভাই, এরা তো couple! একজনকে তুলছো, আরেকজনকে ফেলে রাখছো কেন? সবকেই নিতে হবে।

fun RickShawalaMama(person: Couple) {
    when (person) {
        Couple.Male -> println("Rickshaw wala Male ke uthalo")
        Couple.Female -> println("Rickshaw wala Female ke uthalo")
    }
}

fun main() {
    val p1: Couple = Couple.Male
    val p2: Couple = Couple.Female

    RickShawalaMama(p1)
    RickShawalaMama(p2)
}


