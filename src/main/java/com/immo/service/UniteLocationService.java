package com.immo.service;

import com.immo.dao.UniteLocationDAO;
import com.immo.model.UniteLocation;
import com.immo.model.Immeuble;
import java.math.BigDecimal;
import java.util.List;

public class UniteLocationService {
    private final UniteLocationDAO uniteLocationDAO;

    public UniteLocationService() {
        this.uniteLocationDAO = new UniteLocationDAO();
    }

    public List<UniteLocation> trouverUnitesParImmeuble(Immeuble immeuble) {
        return uniteLocationDAO.findByImmeuble(immeuble);
    }

    public List<UniteLocation> trouverUnitesDisponibles() {
        return uniteLocationDAO.findDisponibles();
    }

    // Ajoutez d'autres méthodes selon vos besoins
}