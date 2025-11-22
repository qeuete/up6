package com.mpt.journal.controller;

import com.mpt.journal.entity.RoleEntity;
import com.mpt.journal.service.RoleService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/roles")
public class RoleController {

    private final RoleService service;

    public RoleController(RoleService service) {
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
            @RequestParam(defaultValue = "false") boolean showDeleted
    ) {
        Sort.Direction direction = dir.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;

        var pageable = PageRequest.of(page, size, Sort.by(direction, sort));
        var result = service.searchActiveOrDeleted(search, showDeleted, pageable);

        model.addAttribute("roles", result.getContent());
        model.addAttribute("page", page);
        model.addAttribute("totalPages", result.getTotalPages());
        model.addAttribute("search", search);
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);
        model.addAttribute("showDeleted", showDeleted);

        return "roles";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute RoleEntity role) {
        service.save(role);
        return "redirect:/roles";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute RoleEntity role) {
        service.save(role);
        return "redirect:/roles";
    }

    @PostMapping("/delete-logical")
    public String deleteLogical(@RequestParam Integer id) {
        service.deleteLogical(id);
        return "redirect:/roles";
    }

    @PostMapping("/delete")
    public String deletePhysical(@RequestParam Integer id) {
        service.deletePhysical(id);
        return "redirect:/roles";
    }

    @PostMapping("/restore")
    public String restore(@RequestParam Integer id) {
        service.restore(id);
        return "redirect:/roles?showDeleted=true";
    }
}
