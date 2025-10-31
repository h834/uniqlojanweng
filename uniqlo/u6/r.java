package u6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;

/* compiled from: LazyBitmapDrawableResource.java */
/* loaded from: classes.dex */
public final class r implements n6.v<BitmapDrawable>, n6.r {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f32210a;

    /* renamed from: b, reason: collision with root package name */
    public final n6.v<Bitmap> f32211b;

    public r(@NonNull Resources resources, @NonNull n6.v<Bitmap> vVar) {
        h7.j.b(resources);
        this.f32210a = resources;
        h7.j.b(vVar);
        this.f32211b = vVar;
    }

    @Override // n6.r
    public final void a() {
        n6.v<Bitmap> vVar = this.f32211b;
        if (vVar instanceof n6.r) {
            ((n6.r) vVar).a();
        }
    }

    @Override // n6.v
    public final void b() {
        this.f32211b.b();
    }

    @Override // n6.v
    public final int c() {
        return this.f32211b.c();
    }

    @Override // n6.v
    @NonNull
    public final Class<BitmapDrawable> d() {
        return BitmapDrawable.class;
    }

    @Override // n6.v
    @NonNull
    public final BitmapDrawable get() {
        return new BitmapDrawable(this.f32210a, this.f32211b.get());
    }
}
