package lec13;

/**
 * 권장되는 클래스 안의 클래스
 */
public class JavaHouseV1 {

    private String address;
    private LivingRoom livingRoom;

    public JavaHouseV1(String address, LivingRoom livingRoom) {
        this.address = address;
        this.livingRoom = livingRoom;
    }

    public static class LivingRoom {
        private double area;

        public LivingRoom(double area) {
            this.area = area;
        }
    }

}
