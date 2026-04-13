package ra.edu.ex05.model;

import java.util.List;
import java.util.UUID;

public class Combo {
    private String id;
    private String name;
    private double price;
    private List<String> itemList; // Danh sách các món trong combo
    private String bannerName;     // Tên file banner

    public Combo() {
        this.id = UUID.randomUUID().toString();
    }

    public Combo(String name, double price, List<String> itemList, String bannerName) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.price = price;
        this.itemList = itemList;
        this.bannerName = bannerName;
    }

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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<String> getItemList() {
        return itemList;
    }

    public void setItemList(List<String> itemList) {
        this.itemList = itemList;
    }

    public String getBannerName() {
        return bannerName;
    }

    public void setBannerName(String bannerName) {
        this.bannerName = bannerName;
    }
}
