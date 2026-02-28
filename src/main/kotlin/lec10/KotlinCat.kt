package lec10

class KotlinCat(
    species: String
) : KotlinAnimal(species, 4) {

    override fun move() {
        println("고양이가 사뿐 사뿐 걸어가~")
    }

}