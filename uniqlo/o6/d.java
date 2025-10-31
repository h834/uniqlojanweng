package o6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: BitmapPool.java */
/* loaded from: classes.dex */
public interface d {
    void a(int i10);

    void b();

    @NonNull
    Bitmap c(int i10, int i11, Bitmap.Config config);

    void d(Bitmap bitmap);

    @NonNull
    Bitmap e(int i10, int i11, Bitmap.Config config);
}
