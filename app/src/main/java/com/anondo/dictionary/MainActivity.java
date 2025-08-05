package com.anondo.dictionary;

import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    EditText edSearch;

    DatabaseHelper dbHelper;

    HashMap<String,String> hashMap;

    ArrayList<HashMap<String,String>> arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listView=findViewById(R.id.listView);
        edSearch=findViewById(R.id.edSearch);
        dbHelper=new DatabaseHelper(MainActivity.this);

        loadData(dbHelper.getAllData());

        edSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                String key = edSearch.getText().toString();
                loadData(dbHelper.searchData(key));

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });



    }

    //==========================================================================================

    public void loadData(Cursor cursor){

     //   Cursor cursor = dbHelper.getAllData();

        if (cursor!=null && cursor.getCount()>0){

            arrayList =new ArrayList<>();

            while (cursor.moveToNext()){

                int id =cursor.getInt(0);
                String word = cursor.getString(1);
                String meaning = cursor.getString(2);
                String partsOfSpeach = cursor.getString(3);
                String example = cursor.getString(4);

                hashMap=new HashMap<>();
                hashMap.put("id",""+id);
                hashMap.put("word",""+word);
                hashMap.put("meaning",""+meaning);
                hashMap.put("partsOfSpeach",""+partsOfSpeach);
                hashMap.put("example",""+example);
                arrayList.add(hashMap);


            }
            listView.setAdapter(new MyAdapter());
        }


    }

    //==========================================================================================

    public class MyAdapter extends BaseAdapter{


        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int i) {
            return null;
        }

        @Override
        public long getItemId(int i) {
            return 0;
        }

        @Override
        public View getView(int position, View view, ViewGroup parent) {
            LayoutInflater inflater = getLayoutInflater();
            View myView = inflater.inflate(R.layout.item, parent , false);

            TextView tvword = myView.findViewById(R.id.tvword);
            TextView tvmeaning = myView.findViewById(R.id.tvmeaning);
            TextView tvexample = myView.findViewById(R.id.tvexample);
            TextView tvworda = myView.findViewById(R.id.tvworda);

            hashMap= arrayList.get(position);

            String word =hashMap.get("word");
            String meaning =hashMap.get("meaning");
            String partsOfSpeach =hashMap.get("partsOfSpeach");
            String example =hashMap.get("example");

            tvword.setText(word);
            tvworda.setText("( "+partsOfSpeach+" )");
            tvmeaning.setText(meaning);
            tvexample.setText(example);


            return myView;
        }
    }

}