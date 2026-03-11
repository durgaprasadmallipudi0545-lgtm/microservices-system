package com.example.user_service.controller;

import com.example.user_service.dto.UserWithOrdersResponse;
import com.example.user_service.entity.User;
import com.example.user_service.service.UserService;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;


@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // 🔓 Health / test endpoint
    @GetMapping("/hello")
    public String getHello() {
        return "hello this is user service";
    }

    // 🔓 Create user
    @PostMapping("/addUser")
    public User createUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    // 🔓 Get all users
    @GetMapping("/getAllUsers")
    public List<User> getAllUsers() {
        return userService.findAllUsers();
    }

    // 🔐 Secured: read user from gateway header
    @GetMapping("/findById/{id}")
    public User getUserById(@PathVariable Long id,
                            @RequestHeader("X-USER") String username) {

        System.out.println("Request from authenticated user: " + username);
        return userService.findByID(id);
    }

    // 🔐 User + Orders (Feign call)
    @GetMapping("/{id}/with-orders")
    public UserWithOrdersResponse getUserWithOrders(@PathVariable Long id) {

      //  System.out.println("Orders requested by user: " + username);
        return userService.getUserWithOrders(id);
    }



    @GetMapping("/export/excel")
    public void exportUsersToExcel(HttpServletResponse response) throws IOException {

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=users.xlsx");

        List<User> users = userService.findAllUsers();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Users");

        // Header row
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("ID");
        headerRow.createCell(1).setCellValue("Name");
        headerRow.createCell(2).setCellValue("Email");

        // Data rows
        int rowNum = 1;
        for (User user : users) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(user.getId());
            row.createCell(1).setCellValue(user.getName());
            row.createCell(2).setCellValue(user.getEmail());
        }

        sheet.autoSizeColumn(0);
        sheet.autoSizeColumn(1);
        sheet.autoSizeColumn(2);

        workbook.write(response.getOutputStream());
        workbook.close();
    }



    @GetMapping("/export/pdf")
    public void exportUsersToPdf(HttpServletResponse response) throws Exception {

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=users.pdf");

        List<User> users = userService.findAllUsers();

        Document document = new Document();
        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();
        document.add(new Paragraph("Users List"));
        document.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(3);
        table.addCell("ID");
        table.addCell("Name");
        table.addCell("Email");

        for (User user : users) {
            table.addCell(String.valueOf(user.getId()));
            table.addCell(user.getName());
            table.addCell(user.getEmail());
        }

        document.add(table);
        document.close();
    }



}
