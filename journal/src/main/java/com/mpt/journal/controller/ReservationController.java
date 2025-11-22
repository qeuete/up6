package com.mpt.journal.controller;

import com.mpt.journal.entity.ReservationEntity;
import com.mpt.journal.entity.ClientEntity;
import com.mpt.journal.entity.TableRestaurantEntity;
import com.mpt.journal.service.ReservationService;
import com.mpt.journal.service.ClientService;
import com.mpt.journal.service.TableRestaurantService;
import com.mpt.journal.service.WaiterService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

@Controller
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;
    private final ClientService clientService;
    private final TableRestaurantService tableService;
    private final WaiterService waiterService;

    public ReservationController(
            ReservationService reservationService,
            ClientService clientService,
            TableRestaurantService tableService,
            WaiterService waiterService
    ) {
        this.reservationService = reservationService;
        this.clientService = clientService;
        this.tableService = tableService;
        this.waiterService = waiterService;
    }

    @GetMapping
    public String list(Model model,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       @RequestParam(defaultValue = "id") String sort,
                       @RequestParam(defaultValue = "asc") String dir,
                       @RequestParam(defaultValue = "") String search,
                       @RequestParam(required = false) String status
    ) {

        Sort.Direction direction = dir.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        if (sort.contains(",")) sort = sort.split(",")[0];
        if (!List.of("id", "startTime", "endTime").contains(sort)) sort = "id";

        var pageResult = reservationService.search(search, PageRequest.of(page, size, Sort.by(direction, sort)));

        if (status != null && !status.isBlank()) {
            var filtered = pageResult.getContent().stream()
                    .filter(r -> status.equalsIgnoreCase(r.getStatus()))
                    .toList();
            pageResult = new org.springframework.data.domain.PageImpl<>(filtered, pageResult.getPageable(), filtered.size());
        }

        model.addAttribute("reservations", pageResult.getContent());
        model.addAttribute("page", page);
        model.addAttribute("totalPages", pageResult.getTotalPages());
        model.addAttribute("clients", clientService.getAll(PageRequest.of(0, 200)).getContent());
        model.addAttribute("tables", tableService.getAll(PageRequest.of(0, 200)).getContent());

        // ✔ Исправление — добавляем официантов
        model.addAttribute("waiters", waiterService.getAll(PageRequest.of(0, 200)).getContent());

        model.addAttribute("search", search);
        model.addAttribute("status", status);
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);

        return "reservations";
    }

    @PostMapping("/add")
    public String add(@RequestParam Integer clientId,
                      @RequestParam Integer tableId,
                      @RequestParam(required = false) String startTime,
                      @RequestParam(required = false) String endTime,
                      @RequestParam(defaultValue = "1") int guestsCount) {

        ClientEntity client = clientService.getById(clientId);
        TableRestaurantEntity table = tableService.getById(tableId);

        if (client == null || table == null) {
            return "redirect:/reservations";
        }

        ReservationEntity r = new ReservationEntity();
        r.setClient(client);
        r.setTable(table);

        try {
            if (startTime != null && !startTime.isBlank())
                r.setStartTime(LocalDateTime.parse(startTime));
        } catch (DateTimeParseException e) {
            r.setStartTime(LocalDateTime.now());
        }

        try {
            if (endTime != null && !endTime.isBlank())
                r.setEndTime(LocalDateTime.parse(endTime));
        } catch (DateTimeParseException e) {
            r.setEndTime(r.getStartTime().plusHours(2));
        }

        r.setGuestsCount(guestsCount);
        r.setStatus("BOOKED");
        reservationService.save(r);

        return "redirect:/reservations";
    }

    @PostMapping("/delete-logical")
    public String deleteLogical(@RequestParam Integer id) {
        reservationService.deleteLogical(id);
        return "redirect:/reservations";
    }

    @PostMapping("/delete")
    public String deletePhysical(@RequestParam Integer id) {
        reservationService.deletePhysical(id);
        return "redirect:/reservations";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("reservation", new ReservationEntity());
        model.addAttribute("clients", clientService.getAll(PageRequest.of(0, 200)).getContent());
        model.addAttribute("tables", tableService.getAll(PageRequest.of(0, 200)).getContent());
        model.addAttribute("waiters", waiterService.getAll(PageRequest.of(0, 200)).getContent());

        return "reservations-create";
    }

    @PostMapping("/create")
    public String create(
            @RequestParam Integer clientId,
            @RequestParam Integer tableId,
            @RequestParam String startTime,
            @RequestParam String endTime,
            @RequestParam int guestsCount
    ) {
        ReservationEntity r = new ReservationEntity();

        r.setClient(clientService.getById(clientId));
        r.setTable(tableService.getById(tableId));
        r.setStartTime(LocalDateTime.parse(startTime));
        r.setEndTime(LocalDateTime.parse(endTime));
        r.setGuestsCount(guestsCount);
        r.setStatus("BOOKED");

        reservationService.save(r);

        return "redirect:/reservations";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        ReservationEntity reservation = reservationService.getById(id);

        model.addAttribute("reservation", reservation);
        model.addAttribute("clients", clientService.getAll(PageRequest.of(0, 200)).getContent());
        model.addAttribute("tables", tableService.getAll(PageRequest.of(0, 200)).getContent());
        model.addAttribute("waiters", waiterService.getAll(PageRequest.of(0, 200)).getContent());

        return "reservations-edit";
    }


    @PostMapping("/edit/{id}")
    public String updateReservation(
            @PathVariable Integer id,
            @RequestParam Integer clientId,
            @RequestParam Integer tableId,
            @RequestParam String startTime,
            @RequestParam String endTime,
            @RequestParam int guestsCount,
            @RequestParam String status
    ) {

        ReservationEntity r = reservationService.getById(id); // существующая запись

        r.setClient(clientService.getById(clientId));
        r.setTable(tableService.getById(tableId));

        r.setStartTime(LocalDateTime.parse(startTime));
        r.setEndTime(LocalDateTime.parse(endTime));

        r.setGuestsCount(guestsCount);
        r.setStatus(status);

        reservationService.save(r); // теперь Hibernate сделает UPDATE

        return "redirect:/reservations";
    }


}
