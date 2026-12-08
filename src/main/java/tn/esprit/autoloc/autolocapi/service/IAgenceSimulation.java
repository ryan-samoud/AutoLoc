package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;

public interface IAgenceSimulation {
    String simuler(Agence agence, int nbJours, VehiculeOffre offre);
}