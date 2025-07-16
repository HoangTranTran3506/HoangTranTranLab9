// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class Ho1angFragment extends Fragment {
    private EditText courseNameEdt, courseDescEdt;
    private RecyclerView courseRV;
    private CourseAdapter adapter;
    private ArrayList<CourseModal> courseModalArrayList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.ho1ang_fragment, container, false);

        // Initializing UI components
        courseNameEdt = view.findViewById(R.id.hoa_EdtCourseName);
        courseDescEdt = view.findViewById(R.id.hoa_EdtCourseDescription);
        Button addBtn = view.findViewById(R.id.hoa_BtnAdd);
        Button saveBtn = view.findViewById(R.id.hoa_BtnSave);
        Button deleteBtn = view.findViewById(R.id.hoa_BtnDelete);
        courseRV = view.findViewById(R.id.hoa_RVCourses);

        loadData();
        buildRecyclerView();

        addBtn.setOnClickListener(v -> {
            courseModalArrayList.add(new CourseModal(courseNameEdt.getText().toString(), courseDescEdt.getText().toString()));
            adapter.notifyItemInserted(courseModalArrayList.size());
        });

        saveBtn.setOnClickListener(v -> saveData());

        deleteBtn.setOnClickListener(v -> deleteAllData());

        return view;
    }

    private void buildRecyclerView() {
        adapter = new CourseAdapter(courseModalArrayList);
        LinearLayoutManager manager = new LinearLayoutManager(getContext());
        courseRV.setHasFixedSize(true);
        courseRV.setLayoutManager(manager);
        courseRV.setAdapter(adapter);
    }

    private void loadData() {
        SharedPreferences sharedPreferences = requireActivity().getSharedPreferences(getString(R.string.shared_preferences), Context.MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString(getString(R.string.courses), null);
        Type type = new TypeToken<ArrayList<CourseModal>>() {
        }.getType();
        courseModalArrayList = gson.fromJson(json, type);
        if (courseModalArrayList == null) {
            courseModalArrayList = new ArrayList<>();
        }
    }

    public void saveData() {
        SharedPreferences sharedPreferences = requireActivity().getSharedPreferences(getString(R.string.shared_preferences), Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson = new Gson();
        String json = gson.toJson(courseModalArrayList);
        editor.putString(getString(R.string.courses), json);
        editor.apply();
        Toast.makeText(getContext(), getString(R.string.saved_array_list_to_shared_preferences), Toast.LENGTH_SHORT).show();
    }

    private void deleteAllData() {
        if (courseModalArrayList.isEmpty()) {
            Toast.makeText(getContext(), getString(R.string.no_data_to_delete), Toast.LENGTH_SHORT).show();
        } else {
            int size = courseModalArrayList.size();
            courseModalArrayList.clear();
            adapter.notifyItemRangeRemoved(0, size);

            SharedPreferences sharedPreferences = requireActivity().getSharedPreferences(getString(R.string.shared_preferences), Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.remove(getString(R.string.courses));
            editor.apply();

            Toast.makeText(getContext(), getString(R.string.all_data_deleted), Toast.LENGTH_SHORT).show();
        }
    }
}
