package repository;

import entity.Assurance;

import java.util.List;

public class AssuranceRepositoryNosql  implements IAssuranceRepository{
    @Override
    public void insert(Assurance assurance) {

    }

    @Override
    public Assurance findById(int id) {
        return null;
    }

    @Override
    public List<Assurance> findAll() {
        return List.of();
    }

    @Override
    public void update(Assurance assurance) {

    }

    @Override
    public void delete(int id) {

    }
}
