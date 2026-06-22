package com.example.table;

import com.example.table.TableService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
@RestController
@CrossOrigin("http://localhost:3004")
public class TableController {
    private final TableService tableService;
    public TableController(TableService tableService) {
        this.tableService = tableService;
    }
    @GetMapping("/table/{a}")
    public String sayTable(@PathVariable int a) {
        return tableService.printTable(a);
    }
}
