package br.com.example.loantrack;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface ItemDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Item item);

    @Update
    void update(Item item);

    @Delete
    void delete(Item item);

    @Query("DELETE FROM itens WHERE id = :id")
    void deleteById(int id);

    @Query("SELECT * FROM itens ORDER BY dataCriacao DESC")
    LiveData<List<Item>> getAllItens();

    @Query("SELECT * FROM itens ORDER BY nome ASC")
    LiveData<List<Item>> getItensOrderedByName();

    @Query("SELECT * FROM itens ORDER BY categoria ASC")
    LiveData<List<Item>> getItensOrderedByCategory();

    @Query("SELECT * FROM itens WHERE id = :id")
    LiveData<Item> getItemById(int id);

    @Query("SELECT COUNT(*) FROM itens")
    int getItemCount();
}