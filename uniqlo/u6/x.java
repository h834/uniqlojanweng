package u6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: UnitBitmapDecoder.java */
/* loaded from: classes.dex */
public final class x implements k6.i<Bitmap, Bitmap> {
    @Override // k6.i
    public final /* bridge */ /* synthetic */ boolean a(@NonNull Bitmap bitmap, @NonNull k6.g gVar) {
        return true;
    }

    @Override // k6.i
    public final n6.v<Bitmap> b(@NonNull Bitmap bitmap, int i10, int i11, @NonNull k6.g gVar) {
        return new a(bitmap);
    }

    /* compiled from: UnitBitmapDecoder.java */
    /* loaded from: classes.dex */
    public static final class a implements n6.v<Bitmap> {

        /* renamed from: a, reason: collision with root package name */
        public final Bitmap f32229a;

        public a(@NonNull Bitmap bitmap) {
            this.f32229a = bitmap;
        }

        @Override // n6.v
        public final int c() {
            return h7.k.c(this.f32229a);
        }

        @Override // n6.v
        @NonNull
        public final Class<Bitmap> d() {
            return Bitmap.class;
        }

        @Override // n6.v
        @NonNull
        public final Bitmap get() {
            return this.f32229a;
        }

        @Override // n6.v
        public final void b() {
        }
    }
}
