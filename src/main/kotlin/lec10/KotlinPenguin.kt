package lec10

class KotlinPenguin(
    species: String
) : KotlinAnimal(species, 2), KotlinSwimable, KotlinFlyable {

    private val wingCount: Int = 2

    override fun move() {
        println("펭귄이 움직입니다~ 꿰꿱")
    }

    // 코틀린은 부모 클래스의 필드를 override할 때 부모클래스 필드에 open 키워드 넣어줘야 함
    // ex) legCount
    override val legCount: Int
        get() = super.legCount + this.wingCount

    override fun act() {
        super<KotlinSwimable>.act()
        super<KotlinFlyable>.act()
    }

//    override val swimability: Int
//        get() = 3

}