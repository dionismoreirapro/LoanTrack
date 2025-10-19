package br.com.example.loantrack;

import androidx.lifecycle.LiveData;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ItemRepository {
    private ItemDao itemDao;
    private LiveData<List<Item>> allItens;
    private LiveData<List<Item>> itensOrderedByName;
    private LiveData<List<Item>> itensOrderedByCategory;
    private Executor executor = Executors.newSingleThreadExecutor();

    public ItemRepository(AppDatabase database) {
        itemDao = database.itemDao();
        allItens = itemDao.getAllItens();
        itensOrderedByName = itemDao.getItensOrderedByName();
        itensOrderedByCategory = itemDao.getItensOrderedByCategory();
    }

    public LiveData<List<Item>> getAllItens() {
        return allItens;
    }

    public LiveData<List<Item>> getItensOrderedByName() {
        return itensOrderedByName;
    }

    public LiveData<List<Item>> getItensOrderedByCategory() {
        return itensOrderedByCategory;
    }

    public void insert(Item item) {
        executor.execute(() -> itemDao.insert(item));
    }

    public void update(Item item) {
        executor.execute(() -> itemDao.update(item));
    }

    public void delete(Item item) {
        executor.execute(() -> itemDao.delete(item));
    }

    public void deleteById(int id) {
        executor.execute(() -> itemDao.deleteById(id));
    }
}