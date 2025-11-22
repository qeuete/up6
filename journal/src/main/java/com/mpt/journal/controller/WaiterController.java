package com.mpt.journal.controller;

import com.mpt.journal.entity.WaiterEntity;
import com.mpt.journal.service.WaiterService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/waiters")
public class WaiterController {

    private final WaiterService service;

    public WaiterController(WaiterService service) {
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
        if (sort.contains(",")) sort = sort.split(",")[0];
        if (!List.of("id", "fullName").contains(sort)) sort = "id";

        var pageResult = service.searchActiveOrDeleted(search, showDeleted,
                PageRequest.of(page, size, Sort.by(direction, sort)));

        model.addAttribute("waiters", pageResult.getContent());
        model.addAttribute("page", page);
        model.addAttribute("totalPages", pageResult.getTotalPages());
        model.addAttribute("search", search);
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);
        model.addAttribute("showDeleted", showDeleted);

        return "waiters";
    }

    @PostMapping("/restore")
    public String restore(@RequestParam Integer id) {
        service.restore(id);
        return "redirect:/waiters?showDeleted=true";
    }


    @PostMapping("/add")
    public String add(@ModelAttribute WaiterEntity waiter) {
        service.save(waiter);
        return "redirect:/waiters";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute WaiterEntity waiter) {
        service.save(waiter);
        return "redirect:/waiters";
    }

    @PostMapping("/delete-logical")
    public String deleteLogical(@RequestParam Integer id) {
        service.deleteLogical(id);
        return "redirect:/waiters";
    }

    @PostMapping("/delete")
    public String deletePhysical(@RequestParam Integer id) {
        service.deletePhysical(id);
        return "redirect:/waiters";
    }
}
