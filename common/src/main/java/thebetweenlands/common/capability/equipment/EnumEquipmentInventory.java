package thebetweenlands.common.capability.equipment;

public enum EnumEquipmentInventory {
    MISC(3, 32), AMULET(1, 3), RING(2, 2);

    public final int id;
    public final int maxSize;

    EnumEquipmentInventory(int id, int maxSize) {
        this.id = id;
        this.maxSize = maxSize;
    }

    public static EnumEquipmentInventory fromId(int id) {
        for (var type : values()) if (type.id == id) return type;
        return null;
    }
}
