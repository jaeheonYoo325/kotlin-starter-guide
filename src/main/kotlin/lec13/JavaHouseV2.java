package lec13;

/**
 * 권장되지 않는 클래스 안의 클래스
 */
public class JavaHouseV2 {

    private String address;
    private LivingRoom livingRoom;

    public JavaHouseV2(String address, LivingRoom livingRoom) {
        this.address = address;
        this.livingRoom = livingRoom;
    }

    public LivingRoom getLivingRoom() {
        return livingRoom;
    }

    public class LivingRoom {
        private double area;

        public LivingRoom(double area) {
            this.area = area;
        }

        public double getArea() {
            return area;
        }
    }

}
