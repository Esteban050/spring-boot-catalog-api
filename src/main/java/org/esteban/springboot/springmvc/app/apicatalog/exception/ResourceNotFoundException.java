package org.esteban.springboot.springmvc.app.apicatalog.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message){
        super(message
        );
    }
}
