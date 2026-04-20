package com.restaurant.hnk24cntt1tranhuunhat007.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Artwork {
    private Long id;

    @NotBlank(message = "Tên tác phẩm khong được để trống")
    @Size(min = 5, max = 150, message = "Tên tác phẩm phải có độ dài từ 5 đến 150 ký tự")
    private String title;
    @NotBlank(message = "Tên tác giả không được để trống")
    private String artist;

    @Min(value = 1000, message = "Năm phải là số nguyên và >=1000 ")
    private String year;
    private String artImage;

    public Artwork() {
    }

    public Artwork(Long id, String title, String artist, String year, String artImage) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.year = year;
        this.artImage = artImage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getArtImage() {
        return artImage;
    }

    public void setArtImage(String artImage) {
        this.artImage = artImage;
    }
}
