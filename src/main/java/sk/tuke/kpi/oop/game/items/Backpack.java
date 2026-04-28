package sk.tuke.kpi.oop.game.items;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.ActorContainer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Backpack implements ActorContainer<Collectible> {
    private List<Collectible> list;
    private String name;
    private int capacity;

    public Backpack(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        this.list = new ArrayList<>();
    }
    @Override
    public @NotNull List<Collectible> getContent() {
        return List.copyOf(list);
    }

    @Override
    public int getCapacity() {
        return capacity;
    }

    @Override
    public int getSize() {
        return list.size();
    }

    @Override
    public @NotNull String getName() {
        return name;
    }

    @Override
    public void add(@NotNull Collectible actor) {

        list.add(actor);
        if(list.size() > capacity) {
            throw new IllegalStateException(String.format("%s is full", name));
        }

    }

    @Override
    public void remove(@NotNull Collectible actor) {
        list.remove(actor);
    }

    @Override
    public void shift() {
        if(!list.isEmpty()) {
            Collectible lastItem = list.remove(list.size() -1);
            list.add(0, lastItem);
        }
    }

    @Override
    public @Nullable Collectible peek() {
        if(list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }


    @NotNull
    @Override
    public Iterator<Collectible> iterator() {

        return list.iterator();
    }
}
