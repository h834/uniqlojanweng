package z6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import n6.v;
import u6.r;

/* compiled from: BitmapDrawableTranscoder.java */
/* loaded from: classes.dex */
public final class b implements e<Bitmap, BitmapDrawable> {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f38075a;

    public b(@NonNull Resources resources) {
        this.f38075a = resources;
    }

    @Override // z6.e
    public final v<BitmapDrawable> a(@NonNull v<Bitmap> vVar, @NonNull k6.g gVar) {
        if (vVar == null) {
            return null;
        }
        return new r(this.f38075a, vVar);
    }
}
