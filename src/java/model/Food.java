package model;

public class Food {



    private String id;
    private String name;
    private String type;
    private String[] nutrient;
    private String hotLevel;
    private int price;

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String[] getNutrient() {
        return this.nutrient;
    }
    public void setNutrient(String[] nutrient) {
        this.nutrient = nutrient;
    }

    // helper: ใช้เวลาอ่านจาก DB
    public void setNutrientFromString(String nutrient) {
        if (nutrient != null && !nutrient.isEmpty()) {
            this.nutrient = nutrient.split(";");
        } else {
            this.nutrient = new String[0];
        }
    }
    public String getNutrientAsString() {
    return (nutrient != null) ? String.join(", ", nutrient) : "";
}

    public String getHotLevel() {
        return hotLevel;
    }
    public void setHotLevel(String hotLevel) {
        this.hotLevel = hotLevel;
    }

    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
}
