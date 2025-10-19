package br.com.example.loantrack;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;

public class ItemViewModel extends ViewModel {
    private ItemRepository repository;
    private LiveData<List<Item>> allItens;
    private LiveData<List<Item>> itensOrderedByName;
    private LiveData<List<Item>> itensOrderedByCategory;

    public ItemViewModel() {
        AppDatabase database = AppDatabase.getDatabase(LoanTrackApp.getContext());
        repository = new ItemRepository(database);
        allItens = repository.getAllItens();
        itensOrderedByName = repository.getItensOrderedByName();
        itensOrderedByCategory = repository.getItensOrderedByCategory();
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
        repository.insert(item);
    }

    public void update(Item item) {
        repository.update(item);
    }

    public void delete(Item item) {
        repository.delete(item);
    }
}