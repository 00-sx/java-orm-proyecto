package com.sportbemy.exe.Service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class ExportService {

    public <T> byte[] exportToExcel(List<T> data, String sheetName, Class<T> clazz) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet(sheetName);

        // Crear estilo para el encabezado
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setColor(IndexedColors.WHITE.getIndex());
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // Obtener campos de la clase
        Field[] fields = clazz.getDeclaredFields();
        
        // Crear fila de encabezado
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < fields.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(getFieldDisplayName(fields[i].getName()));
            cell.setCellStyle(headerStyle);
        }

        // Llenar datos
        for (int i = 0; i < data.size(); i++) {
            Row row = sheet.createRow(i + 1);
            T item = data.get(i);
            
            for (int j = 0; j < fields.length; j++) {
                Cell cell = row.createCell(j);
                fields[j].setAccessible(true);
                
                try {
                    Object value = fields[j].get(item);
                    setCellValue(cell, value);
                } catch (IllegalAccessException e) {
                    cell.setCellValue("");
                }
            }
        }

        // Ajustar ancho de columnas
        for (int i = 0; i < fields.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Convertir a bytes
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();
        
        return outputStream.toByteArray();
    }

    private void setCellValue(Cell cell, Object value) {
        if (value == null) {
            cell.setCellValue("");
        } else if (value instanceof String) {
            cell.setCellValue((String) value);
        } else if (value instanceof Number) {
            cell.setCellValue(((Number) value).doubleValue());
        } else if (value instanceof Boolean) {
            cell.setCellValue((Boolean) value);
        } else if (value instanceof LocalDate) {
            cell.setCellValue(value.toString());
        } else if (value instanceof LocalDateTime) {
            cell.setCellValue(value.toString());
        } else if (value instanceof LocalTime) {
            cell.setCellValue(value.toString());
        } else {
            // Para objetos complejos, intentar obtener el nombre o toString
            if (hasNameField(value)) {
                try {
                    Field nameField = value.getClass().getDeclaredField("name");
                    nameField.setAccessible(true);
                    Object nameValue = nameField.get(value);
                    cell.setCellValue(nameValue != null ? nameValue.toString() : "");
                } catch (Exception e) {
                    cell.setCellValue(value.toString());
                }
            } else {
                cell.setCellValue(value.toString());
            }
        }
    }

    private boolean hasNameField(Object obj) {
        try {
            obj.getClass().getDeclaredField("name");
            return true;
        } catch (NoSuchFieldException e) {
            return false;
        }
    }

    private String getFieldDisplayName(String fieldName) {
        // Convertir nombres de campos a nombres más legibles
        switch (fieldName) {
            case "id": return "ID";
            case "name": return "Nombre";
            case "email": return "Email";
            case "document": return "Documento";
            case "phone": return "Teléfono";
            case "position": return "Posición";
            case "playerStatus": return "Estado";
            case "description": return "Descripción";
            case "title": return "Título";
            case "date": return "Fecha";
            case "time": return "Hora";
            case "duration": return "Duración";
            case "location": return "Ubicación";
            case "status": return "Estado";
            case "type": return "Tipo";
            case "amount": return "Monto";
            case "startDate": return "Fecha Inicio";
            case "endDate": return "Fecha Fin";
            case "format": return "Formato";
            case "maxTeams": return "Máx. Equipos";
            default: return fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
        }
    }
}