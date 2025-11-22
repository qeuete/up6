package com.mpt.journal.controller;

import com.mpt.journal.entity.TableRestaurantEntity;
import com.mpt.journal.service.TableRestaurantService;
import com.mpt.journal.service.WaiterService;
import com.mpt.journal.service.HallService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tables")
public class TableController {

    private final TableRestaurantService tableService;
    private final WaiterService waiterService;
    private final HallService hallService;

    public TableController(TableRestaurantService tableService, WaiterService waiterService, HallService hallService) {
        this.tableService = tableService;
        this.waiterService = waiterService;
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
            @RequestParam(defaultValue = "false") boolean showDeleted,  // <- добавили
            @RequestParam(required = false) Integer hallId,
            @RequestParam(required = false) Integer editId
    ) {

        Sort.Direction direction = dir.equalsIgnoreCase("asc")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;

        if (sort.contains(",")) sort = sort.split(",")[0];
        if (!List.of("id", "tableNumber", "seats").contains(sort)) sort = "id";

        var pageResult = tableService.search(
                search,
                PageRequest.of(page, size, Sort.by(direction, sort)),
                showDeleted       // <- передаем в сервис
        );

        model.addAttribute("tables", pageResult.getContent());
        model.addAttribute("waiters", waiterService.getAll(PageRequest.of(0, 200)).getContent());
        model.addAttribute("halls", hallService.getAll(PageRequest.of(0, 200)).getContent());

        model.addAttribute("page", page);
        model.addAttribute("totalPages", pageResult.getTotalPages());
        model.addAttribute("search", search);
        model.addAttribute("hallId", hallId);
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);
        model.addAttribute("editId", editId);

        model.addAttribute("showDeleted", showDeleted); // <- важное новое поле

        return "tables";
    }


    @PostMapping("/add")
    public String add(@ModelAttribute TableRestaurantEntity table,
                      @RequestParam(required = false) Integer waiterId,
                      @RequestParam(required = false) Integer hallId) {

        if (waiterId != null) {
            table.setWaiter(waiterService.getById(waiterId));
        }
        if (hallId != null) {
            table.setHall(hallService.getById(hallId));
        }
        tableService.save(table);
        return "redirect:/tables";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute TableRestaurantEntity table,
                         @RequestParam(required = false) Integer waiterId,
                         @RequestParam(required = false) Integer hallId) {

        if (waiterId != null) {
            table.setWaiter(waiterService.getById(waiterId));
        }
        if (hallId != null) {
            table.setHall(hallService.getById(hallId));
        }

        tableService.save(table);
        return "redirect:/tables";
    }

    @PostMapping("/delete-logical")
    public String deleteLogical(@RequestParam Integer id) {
        tableService.deleteLogical(id);
        return "redirect:/tables";
    }

    @PostMapping("/restore")
    public String restore(@RequestParam Integer id) {
        tableService.restore(id);
        return "redirect:/tables";
    }

    @PostMapping("/delete")
    public String deletePhysical(@RequestParam Integer id) {
        tableService.deletePhysical(id);
        return "redirect:/tables";
    }
}
