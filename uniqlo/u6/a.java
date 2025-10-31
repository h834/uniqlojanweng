package u6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;

/* compiled from: BitmapDrawableDecoder.java */
/* loaded from: classes.dex */
public final class a<DataType> implements k6.i<DataType, BitmapDrawable> {

    /* renamed from: a, reason: collision with root package name */
    public final k6.i<DataType, Bitmap> f32164a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f32165b;

    public a(@NonNull Resources resources, @NonNull k6.i<DataType, Bitmap> iVar) {
        this.f32165b = resources;
        this.f32164a = iVar;
    }

    @Override // k6.i
    public final boolean a(@NonNull DataType datatype, @NonNull k6.g gVar) {
        return this.f32164a.a(datatype, gVar);
    }

    @Override // k6.i
    public final n6.v<BitmapDrawable> b(@NonNull DataType datatype, int i10, int i11, @NonNull k6.g gVar) {
        n6.v<Bitmap> b9 = this.f32164a.b(datatype, i10, i11, gVar);
        if (b9 == null) {
            return null;
        }
        return new r(this.f32165b, b9);
    }
}
