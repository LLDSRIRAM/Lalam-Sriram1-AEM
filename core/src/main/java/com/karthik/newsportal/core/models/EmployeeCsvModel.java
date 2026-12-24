package com.karthik.newsportal.core.models;

import com.day.cq.dam.api.Asset;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Model(adaptables = SlingHttpServletRequest.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class EmployeeCsvModel {

    @ValueMapValue
    private String csvFile; // File Reference from Content Fragment

    @Inject
    private org.apache.sling.api.resource.ResourceResolver resourceResolver;

    private List<Employee> employees = new ArrayList<>();

    @PostConstruct
    protected void init() {

        Resource assetResource = resourceResolver.getResource(csvFile);

        if (assetResource == null) {
            return;
        }

        Asset asset = assetResource.adaptTo(Asset.class);

        if (asset == null) {
            return;
        }

        try (InputStream is = asset.getOriginal().getStream();
                InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8);
                CSVParser parser = CSVFormat.DEFAULT
                        .withFirstRecordAsHeader()
                        .parse(reader)) {

            for (CSVRecord record : parser) {

                Employee emp = new Employee();

                emp.setEmpId(record.get("empId"));
                emp.setEmpName(record.get("empName"));
                emp.setEmail(record.get("email"));
                emp.setPhone(record.get("phoneNumber"));
                emp.setLocation(record.get("location"));

                employees.add(emp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Employee> getEmployees() {
        return employees;
    }
}
