package com.pluralsight.demo.internship.exception;

public class DuplicateInternshipException extends RuntimeException {

    public DuplicateInternshipException(String title, String company) {
        super(company + " already has an internship called " + title);
    }
}
