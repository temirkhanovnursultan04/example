package kz.nurs.root.service;

import kz.nurs.root.model.Person;

import java.util.ArrayList;
import java.util.List;

public class PersonService {
    private final List<Person> persons = new ArrayList<>();

    public void add(Person person) {
        persons.add(person);
    }

    public List<Person> getAll() {
        return persons;
    }

    public Person get(int id) {
        return persons.get(id);
    }

    public void delete(int id) {
        persons.remove(id);
    }

    public void update(int id, Person person) {
        persons.set(id, person);
    }

    public void clear() {
        persons.clear();
    }

    public int size() {
        return persons.size();
    }
}
