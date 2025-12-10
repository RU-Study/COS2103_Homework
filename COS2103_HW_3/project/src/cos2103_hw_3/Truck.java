package cos2103_hw_3;

public class Truck {
    public String id;
    public int type; // [0] = 6 ล้อ [1] = 10 ล้อ [2] = รถพ่วง

    Truck(String id, int type) {
        this.id = id;
        this.type = type;
    }

    public String getType() {
        switch (type) {
            case 0: return "รถบรรทุก 6 ล้อ";
            case 1: return "รถบรรทุก 10 ล้อ";
            case 2: return "รถพ่วง";
            default:return "-";
        }
    }
}
