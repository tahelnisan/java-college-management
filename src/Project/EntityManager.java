package Project;

import java.io.Serializable;
import java.util.ArrayList;

public abstract class EntityManager<T> implements Serializable {
    private static final long serialVersionUID = 1L;


    protected ArrayList<T> entities;

    public EntityManager() {
        this.entities = new ArrayList<>();
    }

    public abstract String getEntityName(T entity);

    public void add(T entity) {
        entities.add(entity);
    }

    public void remove(String name) {
        T toRemove = find(name);
        if (toRemove != null) {
            entities.remove(toRemove);
        }
    }

    public T find(String name) {
        for (T entity : entities) {
            if (getEntityName(entity).equals(name)) {
                return entity;
            }
        }
        return null;
    }

    public boolean isExist(String name) {
        return find(name) != null;
    }


    public ArrayList<T> getAll() {
        return entities;
    }

    public int getCount() {
        return entities.size();
    }
}