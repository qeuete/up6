package com.mpt.journal.controller;

import com.mpt.journal.entity.HallEntity;
import com.mpt.journal.service.HallService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;


import java.util.List;

@Controller
@RequestMapping("/halls")
public class HallController {

    private final HallService service;

    public HallController(HallService service) {
        this.service = service;
    }

    @GetMapping
    public String list(
            Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String dir,
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "false") boolean showDeleted,
            @RequestParam(required = false) Integer editId

    ) {
        Sort.Direction direction = dir.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;

        Page<HallEntity> groups = service.searchWithDeleted(search, showDeleted,
                PageRequest.of(page, size, Sort.by(direction, sort)));

        model.addAttribute("halls", groups.getContent());
        model.addAttribute("page", page);
        model.addAttribute("totalPages", groups.getTotalPages());
        model.addAttribute("search", search);
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);
        model.addAttribute("showDeleted", showDeleted);
        model.addAttribute("editId", editId);
        return "halls";
    }

    @PostMapping("/restore")
    public String restore(@RequestParam Integer id) {
        service.restore(id);
        return "redirect:/halls?showDeleted=true";
    }


    @PostMapping("/add")
    public String add(@ModelAttribute HallEntity hall) {
        // Можно также использовать saveFromDto если форма отправляет DTO; здесь — entity
        service.save(hall);
        return "redirect:/halls";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute HallEntity hallFromForm) {
        if (hallFromForm.getId() == null) {
            // Если нет id — просто добавляем новый
            service.save(hallFromForm);
            return "redirect:/halls";
        }

        // Загружаем существующую сущность из БД и обновляем только нужные поля
        HallEntity existing = service.getById(hallFromForm.getId());
        if (existing == null) {
            // можно логировать или вернуть ошибку, но чтобы не ломать — редирект
            return "redirect:/halls";
        }

        existing.setName(hallFromForm.getName());
        // НЕ вызываем existing.setTables(hallFromForm.getTables()) — это привело бы к ошибке
        service.save(existing);

        return "redirect:/halls";
    }


    @PostMapping("/delete-logical")
    public String deleteLogical(@RequestParam Integer id) {
        service.deleteLogical(id);
        return "redirect:/halls";
    }

    @PostMapping("/delete")
    public String deletePhysical(@RequestParam Integer id) {
        service.deletePhysical(id);
        return "redirect:/halls";
    }
}
