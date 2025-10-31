package z6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import n6.v;

/* compiled from: DrawableBytesTranscoder.java */
/* loaded from: classes.dex */
public final class c implements e<Drawable, byte[]> {

    /* renamed from: a, reason: collision with root package name */
    public final o6.d f38076a;

    /* renamed from: b, reason: collision with root package name */
    public final e<Bitmap, byte[]> f38077b;

    /* renamed from: c, reason: collision with root package name */
    public final e<y6.c, byte[]> f38078c;

    public c(@NonNull o6.d dVar, @NonNull a aVar, @NonNull d dVar2) {
        this.f38076a = dVar;
        this.f38077b = aVar;
        this.f38078c = dVar2;
    }

    @Override // z6.e
    public final v<byte[]> a(@NonNull v<Drawable> vVar, @NonNull k6.g gVar) {
        Drawable drawable = vVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f38077b.a(u6.d.e(((BitmapDrawable) drawable).getBitmap(), this.f38076a), gVar);
        }
        if (drawable instanceof y6.c) {
            return this.f38078c.a(vVar, gVar);
        }
        return null;
    }
}
