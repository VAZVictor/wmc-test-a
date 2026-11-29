package at.htl.lostfound.dao;

public interface Entity<T> {
    Long id();
    T withId(long newId);
}