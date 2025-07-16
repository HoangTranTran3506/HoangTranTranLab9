// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;
import androidx.fragment.app.Fragment;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Tr2anFragment extends Fragment {
    private EditText fileNameEdt, fileContentEdt;
    private TextView fileListTv;
    private List<String> fileNames;
    private static final int MAX_FILES = 3;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.tr2an_fragment, container, false);

        fileNameEdt = view.findViewById(R.id.hoa_activity_internalstorage_filename);
        fileContentEdt = view.findViewById(R.id.hoa_activity_internalstorage_filecontents);
        Button createFileBtn = view.findViewById(R.id.hoa_activity_internalstorage_create);
        Button deleteFileBtn = view.findViewById(R.id.hoa_activity_internalstorage_delete);
        Button writeFileBtn = view.findViewById(R.id.hoa_activity_internalstorage_write);
        Button readFileBtn = view.findViewById(R.id.hoa_activity_internalstorage_read);
        fileListTv = view.findViewById(R.id.hoa_activity_internalstorage_filelist);

        fileNames = loadFileListFromPreferences();

        createFileBtn.setOnClickListener(v -> createFile());
        deleteFileBtn.setOnClickListener(v -> deleteFile());
        writeFileBtn.setOnClickListener(v -> writeFile());
        readFileBtn.setOnClickListener(v -> readFile());

        updateFileListDisplay();

        return view;
    }

    private void createFile() {
        String fileName = fileNameEdt.getText().toString().trim();
        if (fileName.isEmpty()) {
            Toast.makeText(getContext(), R.string.file_name_missing, Toast.LENGTH_SHORT).show();
            return;
        }

        ToggleButton fileTypeToggle = requireView().findViewById(R.id.hoa_activity_internalstorage_filetype);
        boolean isPersistentFile = fileTypeToggle.isChecked();

        if (fileNames.size() >= MAX_FILES) {
            String oldFileName = fileNames.remove(0);
            deleteFileFromStorage(oldFileName, isPersistentFile);
        }

        File file = isPersistentFile ? new File(requireContext().getFilesDir(), fileName) :
                new File(requireContext().getCacheDir(), fileName);

        if (!file.exists()) {
            try {
                boolean created = file.createNewFile();
                if (created) {
                    Toast.makeText(getContext(), getString(R.string.file_created) + fileName, Toast.LENGTH_SHORT).show();
                    fileNames.add(fileName);
                    saveFileListToPreferences();
                    updateFileListDisplay();
                } else {
                    Toast.makeText(getContext(), R.string.file_already_exists, Toast.LENGTH_SHORT).show();
                }
            } catch (IOException e) {
                Toast.makeText(getContext(), R.string.file_creation_failed, Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(getContext(), R.string.file_already_exists, Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteFile() {
        String fileName = fileNameEdt.getText().toString().trim();
        if (fileName.isEmpty()) {
            Toast.makeText(getContext(), R.string.file_name_missing, Toast.LENGTH_SHORT).show();
            return;
        }

        ToggleButton fileTypeToggle = requireView().findViewById(R.id.hoa_activity_internalstorage_filetype);
        boolean isPersistentFile = fileTypeToggle.isChecked();

        File targetFile = isPersistentFile ? new File(requireContext().getFilesDir(), fileName) :
                new File(requireContext().getCacheDir(), fileName);

        if (targetFile.exists()) {
            if (fileNames.remove(fileName)) {
                deleteFileFromStorage(fileName, isPersistentFile);
                saveFileListToPreferences();
                updateFileListDisplay();
            }
        } else {
            Toast.makeText(getContext(), R.string.file_not_found_in_selected_storage, Toast.LENGTH_SHORT).show();
        }
    }

    private void writeFile() {
        String fileName = fileNameEdt.getText().toString().trim();
        String fileContent = fileContentEdt.getText().toString().trim();

        if (fileName.isEmpty() || fileContent.isEmpty()) {
            Toast.makeText(requireContext(), R.string.file_name_or_content_missing, Toast.LENGTH_SHORT).show();
            return;
        }

        ToggleButton fileTypeToggle = requireView().findViewById(R.id.hoa_activity_internalstorage_filetype); // Ensure correct ID
        boolean isPersistentFile = fileTypeToggle.isChecked();

        File file = new File(isPersistentFile ? requireContext().getFilesDir() : requireContext().getCacheDir(), fileName);

        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(fileContent.getBytes(StandardCharsets.UTF_8));
            fileContentEdt.setText(""); // Clear content after writing
            Toast.makeText(requireContext(), R.string.file_written, Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Log.e(getString(R.string.filewriteerror), getString(R.string.error_writing_file1) + fileName, e);
            Toast.makeText(requireContext(), R.string.error_writing_file, Toast.LENGTH_SHORT).show();
        }
    }

    private void readFile() {
        String fileName = fileNameEdt.getText().toString().trim();

        if (fileName.isEmpty()) {
            Toast.makeText(requireContext(), R.string.file_name_missing, Toast.LENGTH_SHORT).show();
            return;
        }

        ToggleButton fileTypeToggle = requireView().findViewById(R.id.hoa_activity_internalstorage_filetype); // Ensure correct ID
        boolean isPersistentFile = fileTypeToggle.isChecked();

        File file = new File(isPersistentFile ? requireContext().getFilesDir() : requireContext().getCacheDir(), fileName);

        try (FileInputStream fis = new FileInputStream(file);
             InputStreamReader inputStreamReader = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader reader = new BufferedReader(inputStreamReader)) {

            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append(getString(R.string.underline));
            }

            fileContentEdt.setText(content.toString());
        } catch (IOException e) {
            Log.e(getString(R.string.filereaderror), getString(R.string.error_reading_file1) + fileName, e);
            Toast.makeText(requireContext(), R.string.error_reading_file, Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteFileFromStorage(String fileName, boolean isPersistentFile) {
        Context context = requireContext();
        File file = new File(isPersistentFile ? context.getFilesDir() : context.getCacheDir(), fileName);

        if (file.exists()) {
            if (file.delete()) {
                Toast.makeText(context, R.string.file_deleted, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, R.string.file_deleted_fail, Toast.LENGTH_SHORT).show();
                Log.e(getString(R.string.filedeleteerror), getString(R.string.failed_to_delete_file) + fileName);
            }
        } else {
            Toast.makeText(context, R.string.file_not_found_in_selected_storage, Toast.LENGTH_SHORT).show();
        }
    }


    private void updateFileListDisplay() {
        StringBuilder fileList = new StringBuilder();
        for (String fileName : fileNames) {
            fileList.append(fileName).append(getString(R.string.underline));
        }
        fileListTv.setText(fileList.toString());
    }

    private void saveFileListToPreferences() {
        SharedPreferences sharedPreferences = requireActivity().getSharedPreferences(getString(R.string.fileprefs), 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        String fileListStr = String.join(getString(R.string.what), fileNames);
        editor.putString(getString(R.string.filelist), fileListStr);
        editor.apply();
    }

    private List<String> loadFileListFromPreferences() {
        SharedPreferences sharedPreferences = requireActivity().getSharedPreferences(getString(R.string.fileprefs), 0);
        String fileListStr = sharedPreferences.getString(getString(R.string.filelist), "");

        List<String> fileList = new ArrayList<>();
        if (!fileListStr.isEmpty()) {
            String[] files = fileListStr.split(getString(R.string.what));
            fileList.addAll(Arrays.asList(files));
        }
        return fileList;
    }
}
