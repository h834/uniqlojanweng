package o6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: BitmapPoolAdapter.java */
/* loaded from: classes.dex */
public class e implements d {
    @Override // o6.d
    @NonNull
    public final Bitmap c(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // o6.d
    public void d(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // o6.d
    @NonNull
    public final Bitmap e(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // o6.d
    public final void b() {
    }

    @Override // o6.d
    public final void a(int i10) {
    }
}
