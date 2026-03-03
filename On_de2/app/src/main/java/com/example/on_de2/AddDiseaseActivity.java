package com.example.on_de2;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.*;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.*;

import com.example.on_de2.api.ApiService;

import java.io.File;
import java.io.FileOutputStream;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddDiseaseActivity extends AppCompatActivity {

    private ImageView img;
    private EditText edtDesc;
    private Bitmap bmp;
    private int userId;

    private final ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), r -> {
                try {
                    if (r.getResultCode() == RESULT_OK && r.getData() != null) {
                        if (r.getData().getExtras() != null)
                            bmp = (Bitmap) r.getData().getExtras().get("data");
                        else {
                            Uri uri = r.getData().getData();
                            bmp = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                        }
                        img.setImageBitmap(bmp);
                    }
                } catch (Exception ignored) {}
            });

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_add_disease);

        userId = getIntent().getIntExtra("USER_ID", -1);
        img = findViewById(R.id.imageViewDisease);
        edtDesc = findViewById(R.id.editTextDescription);

        findViewById(R.id.buttonChooseImage).setOnClickListener(v -> chooseImage());
        findViewById(R.id.buttonSave).setOnClickListener(v -> upload());
    }

    private void chooseImage() {
        new AlertDialog.Builder(this)
                .setItems(new String[]{"Chụp ảnh", "Thư viện"}, (d, w) -> {
                    Intent i = (w == 0)
                            ? new Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                            : new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    launcher.launch(i);
                }).show();
    }

    private void upload() {
        if (bmp == null) { toast("Chọn ảnh"); return; }

        File f = new File(getCacheDir(), "img.jpg");
        try (FileOutputStream fos = new FileOutputStream(f)) {
            bmp.compress(Bitmap.CompressFormat.JPEG, 90, fos);
        } catch (Exception e) { return; }

        MultipartBody.Part imgPart = MultipartBody.Part.createFormData(
                "image", f.getName(),
                RequestBody.create(MediaType.parse("image/jpeg"), f)
        );

        ApiService.get().uploadDisease(
                imgPart,
                RequestBody.create(MediaType.parse("text/plain"), edtDesc.getText().toString()),
                RequestBody.create(MediaType.parse("text/plain"), String.valueOf(userId))
        ).enqueue(new Callback<ResponseBody>() {
            @Override public void onResponse(Call<ResponseBody> c, Response<ResponseBody> r) {
                toast(r.isSuccessful() ? "Thành công" : "Thất bại");
                if (r.isSuccessful()) reset();
            }
            @Override public void onFailure(Call<ResponseBody> c, Throwable t) { toast("Lỗi"); }
        });
    }

    private void reset() {
        bmp = null;
        img.setImageResource(android.R.drawable.ic_menu_gallery);
        edtDesc.setText("");
    }

    private void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_SHORT).show(); }
}