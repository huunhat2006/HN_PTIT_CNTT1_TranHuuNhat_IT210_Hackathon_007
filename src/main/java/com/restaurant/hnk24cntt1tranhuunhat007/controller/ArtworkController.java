package com.restaurant.hnk24cntt1tranhuunhat007.controller;

import com.restaurant.hnk24cntt1tranhuunhat007.model.Artwork;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ArtworkController {

    private final String UPLOAD_DIR = "C:/Users/nhatt/IdeaProjects/HN-K24-CNTT1-TranHuuNhat-007/src/main/img/";

    List<Artwork> artworks = new ArrayList<>();
    @GetMapping("/artwork-list")
    public String showArtworkList(@RequestParam(value = "keyword", required = false) String keyword,
                                  Model model) {

        List<Artwork> result = artworks;

        if (keyword != null && !keyword.isEmpty()) {
            String key = keyword.toLowerCase();

            result = artworks.stream()
                    .filter(a ->
                            a.getTitle().toLowerCase().contains(key) ||
                                    a.getArtist().toLowerCase().contains(key)
                    )
                    .toList();
        }

        model.addAttribute("artworks", result);
        return "artwork-list";
    }

    @GetMapping("/artwork-list/add")
    public String showAddArtworkForm(Model model) {
        model.addAttribute("artwork", new Artwork());
        return "addArtwork";
    }

    @PostMapping("/artwork-list/add")
    public String addArtwork(@Valid @ModelAttribute Artwork artwork,
                             BindingResult result,
                             @RequestParam("file") MultipartFile file) throws IOException {

        if (result.hasErrors()) {
            return "addArtwork";
        }

        Long newId = artworks.stream()
                .mapToLong(Artwork::getId)
                .max()
                .orElse(0L) + 1;

        artwork.setId(newId);

        if (!file.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            file.transferTo(new File(UPLOAD_DIR + fileName));
            artwork.setArtImage(fileName);
        } else {
            artwork.setArtImage("default.jpg");
        }

        artworks.add(artwork);
        return "redirect:/artwork-list";
    }

    @GetMapping("/artwork-list/{id}/edit")
    public String editArtwork(@PathVariable("id") Long id, Model model) {
        Artwork found = artworks.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);

        model.addAttribute("artwork", found);
        return "fixArtwork";
    }

    @PostMapping("/artwork-list/{id}/edit")
    public String updateArtwork(@PathVariable("id") Long id,
                                @ModelAttribute Artwork artwork,
                                @RequestParam("file") MultipartFile file) throws IOException {

        for (int i = 0; i < artworks.size(); i++) {
            if (artworks.get(i).getId().equals(id)) {

                artwork.setId(id);

                if (!file.isEmpty()) {
                    String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                    file.transferTo(new File(UPLOAD_DIR + fileName));
                    artwork.setArtImage(fileName);
                } else {
                    artwork.setArtImage(artworks.get(i).getArtImage());
                }

                artworks.set(i, artwork);
                break;
            }
        }

        return "redirect:/artwork-list";
    }

    @GetMapping("/artwork-list/{id}/delete")
    public String confirmDelete(@PathVariable("id") Long id, Model model) {
        model.addAttribute("id", id);
        return "confirmDelete";
    }

    @PostMapping("/artwork-list/{id}/delete")
    public String deleteArtwork(@PathVariable("id") Long id) {
        artworks.removeIf(a -> a.getId().equals(id));
        return "redirect:/artwork-list";
    }
}