package tn.esprit.autoloc.autolocapi.service;



public interface IGenericService<T, K>
    extends ICheckGenericService<T>,IReadGenericService<T,K>,IWriteGenericService<T,K>{
}