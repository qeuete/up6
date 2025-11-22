package com.mpt.journal.controller;

import com.mpt.journal.entity.ClientEntity;
import com.mpt.journal.service.ClientService;
import com.mpt.journal.service.HallService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;
    private final HallService hallService;

    public ClientController(ClientService clientService, HallService hallService) {
        this.clientService = clientService;
        this.hallService = hallService;
    }

    @GetMapping
    public String list(
            Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String dir,
            @RequestParam(defaultValue = "") String search,
            @RequestParam(required = false) Integer hallId,
            @RequestParam(defaultValue = "false") boolean showDeleted,
            @RequestParam(required = false) Integer editId
    ) {

        Sort.Direction direction = dir.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;

        Page<ClientEntity> pageResult;

        if (search == null || search.isBlank())
            pageResult = clientService.getAll(PageRequest.of(page, size, Sort.by(direction, sort)));
        else
            pageResult = clientService.search(search, PageRequest.of(page, size, Sort.by(direction, sort)));

        // Фильтрация по deleted
        var filtered = pageResult.getContent().stream()
                .filter(c -> showDeleted == c.isDeleted())
                .toList();

        pageResult = new org.springframework.data.domain.PageImpl<>(filtered, pageResult.getPageable(), filtered.size());

        model.addAttribute("clients", filtered);
        model.addAttribute("page", page);
        model.addAttribute("totalPages", pageResult.getTotalPages());
        model.addAttribute("halls", hallService.getAll(PageRequest.of(0, 200)).getContent());
        model.addAttribute("hallId", hallId);
        model.addAttribute("search", search);
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);
        model.addAttribute("showDeleted", showDeleted);
        model.addAttribute("editId", editId);

        return "clients";
    }


    @PostMapping("/add")
    public String add(@ModelAttribute ClientEntity client, @RequestParam(required = false) Integer hallId) {

        if (hallId != null) {
            client.setHall(hallService.getById(hallId));
        }

        clientService.save(client);
        return "redirect:/clients";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute ClientEntity client, @RequestParam(required = false) Integer hallId) {

        if (hallId != null) {
            client.setHall(hallService.getById(hallId));
        }

        clientService.save(client);
        return "redirect:/clients";
    }

    @PostMapping("/delete-logical")
    public String deleteLogical(@RequestParam Integer id) {
        clientService.deleteLogical(id);
        return "redirect:/clients";
    }

    @PostMapping("/restore")
    public String restore(@RequestParam Integer id) {
        clientService.restore(id);
        return "redirect:/clients?showDeleted=true";
    }

    @PostMapping("/delete")
    public String deletePhysical(@RequestParam Integer id) {
        clientService.deletePhysical(id);
        return "redirect:/clients";
    }
}
