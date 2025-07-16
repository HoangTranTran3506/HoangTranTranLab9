// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.ViewHolder> {

private final ArrayList<CourseModal> courseModalArrayList;

public CourseAdapter(ArrayList<CourseModal> courseModalArrayList) {
    this.courseModalArrayList = courseModalArrayList;
}

@NonNull
@Override
public CourseAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.course_rv_item, parent, false);
    return new ViewHolder(view);
}

@Override
public void onBindViewHolder(@NonNull CourseAdapter.ViewHolder holder, int position) {
    CourseModal modal = courseModalArrayList.get(position);
    holder.courseNameTV.setText(modal.getCourseName());
    holder.courseDescTV.setText(modal.getCourseDescription());
}

@Override
public int getItemCount() {
    return courseModalArrayList.size();
}

public static class ViewHolder extends RecyclerView.ViewHolder {

    private final TextView courseNameTV;
    private final TextView courseDescTV;

    public ViewHolder(@NonNull View itemView) {
        super(itemView);

        courseNameTV = itemView.findViewById(R.id.hoa_TVCourseName);
        courseDescTV = itemView.findViewById(R.id.hoa_TVCourseDescription);
    }
}
}

