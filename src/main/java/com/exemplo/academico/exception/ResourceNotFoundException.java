package com.exemplo.academico.exception;
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String recurso, Long id) {
        super(recurso + " não encontrado(a) com id " + id);
    }
}
