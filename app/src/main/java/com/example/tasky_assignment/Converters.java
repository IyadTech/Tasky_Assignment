package com.example.tasky_assignment;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import androidx.room.TypeConverter;

import java.io.ByteArrayOutputStream;

public class Converters {
    @TypeConverter
    public static byte[] getBitmapAsByteArray(Bitmap bitmap) {
        if (bitmap == null) return null;


        Bitmap resizedBitmap = Bitmap.createScaledBitmap(bitmap, 300, 300, true);


        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        resizedBitmap.compress(Bitmap.CompressFormat.JPEG, 70, outputStream);

        return outputStream.toByteArray();
    }

    @TypeConverter
    public static Bitmap getByteArrayAsBitmap(byte[] bytes) {
        if (bytes == null) return null;
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
    }
}
