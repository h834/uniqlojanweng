package u6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: BitmapResource.java */
/* loaded from: classes.dex */
public final class d implements n6.v<Bitmap>, n6.r {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f32171a;

    /* renamed from: b, reason: collision with root package name */
    public final o6.d f32172b;

    public d(@NonNull Bitmap bitmap, @NonNull o6.d dVar) {
        if (bitmap != null) {
            this.f32171a = bitmap;
            if (dVar != null) {
                this.f32172b = dVar;
                return;
            }
            throw new NullPointerException("BitmapPool must not be null");
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    public static d e(Bitmap bitmap, @NonNull o6.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new d(bitmap, dVar);
    }

    @Override // n6.r
    public final void a() {
        this.f32171a.prepareToDraw();
    }

    @Override // n6.v
    public final void b() {
        this.f32172b.d(this.f32171a);
    }

    @Override // n6.v
    public final int c() {
        return h7.k.c(this.f32171a);
    }

    @Override // n6.v
    @NonNull
    public final Class<Bitmap> d() {
        return Bitmap.class;
    }

    @Override // n6.v
    @NonNull
    public final Bitmap get() {
        return this.f32171a;
    }
}
