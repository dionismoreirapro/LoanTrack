package br.com.example.loantrack;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

public class ItemAdapter extends ArrayAdapter<Item> {
    private Context context;
    private List<Item> itens;
    private boolean destacarEmprestaveis;

    public ItemAdapter(Context context, List<Item> itens) {
        super(context, R.layout.list_item, itens);
        this.context = context;
        this.itens = itens;
        this.destacarEmprestaveis = true;
    }

    public void setDestacarEmprestaveis(boolean destacar) {
        this.destacarEmprestaveis = destacar;
        notifyDataSetChanged();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        View rowView = inflater.inflate(R.layout.list_item, parent, false);

        TextView textNome = rowView.findViewById(R.id.textNome);
        TextView textCategoria = rowView.findViewById(R.id.textCategoria);
        TextView textEstado = rowView.findViewById(R.id.textEstado);
        TextView textDisponivel = rowView.findViewById(R.id.textDisponivel);

        Item item = itens.get(position);

        textNome.setText(item.getNome());
        textCategoria.setText(context.getString(R.string.label_categoria) + ": " + item.getCategoria());
        textEstado.setText(context.getString(R.string.label_estado) + ": " + item.getEstado());

        if (item.isEmprestavel()) {
            textDisponivel.setText(context.getString(R.string.label_emprestavel));
            if (destacarEmprestaveis) {
                textDisponivel.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
                textNome.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
            } else {
                textDisponivel.setTextColor(context.getResources().getColor(android.R.color.darker_gray));
            }
        } else {
            textDisponivel.setText(context.getString(android.R.string.no));
            textDisponivel.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
        }

        return rowView;
    }
}