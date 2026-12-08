package com.icecream.decorator;

public enum CustomizationType {
    CHOCOLATE_SAUCE("Chocolate sauce", "SAUCE"),
    CARAMEL_SAUCE("Caramel sauce", "SAUCE"),
    SPRINKLES("Sprinkles", null),
    NUTS("Nuts", null),
    GIFT_BOX("Gift box", null),
    EXPRESS_DELIVERY("Express delivery", "DELIVERY"),
    SCHEDULED_DELIVERY("Scheduled delivery", "DELIVERY");

    private final String label;
    private final String exclusiveGroup;

    CustomizationType(String label, String exclusiveGroup) {
        this.label = label;
        this.exclusiveGroup = exclusiveGroup;
    }

    public String getLabel() {
        return label;
    }

    public String getExclusiveGroup() {
        return exclusiveGroup;
    }

    public String getGroupForDisplay() {
        if (exclusiveGroup == null) {
            return "DECORATOR";
        }
        return exclusiveGroup;
    }

    public boolean conflictsWith(CustomizationType other) {
        if (this == other) {
            return true;
        }
        return exclusiveGroup != null && exclusiveGroup.equals(other.exclusiveGroup);
    }

}
