package u6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import java.io.File;

/* compiled from: BitmapDrawableEncoder.java */
/* loaded from: classes.dex */
public final class b implements k6.j<BitmapDrawable> {

    /* renamed from: a, reason: collision with root package name */
    public final o6.d f32166a;

    /* renamed from: b, reason: collision with root package name */
    public final k6.j<Bitmap> f32167b;

    public b(o6.d dVar, c cVar) {
        this.f32166a = dVar;
        this.f32167b = cVar;
    }

    @Override // k6.d
    public final boolean a(@NonNull Object obj, @NonNull File file, @NonNull k6.g gVar) {
        return this.f32167b.a(new d(((BitmapDrawable) ((n6.v) obj).get()).getBitmap(), this.f32166a), file, gVar);
    }

    @Override // k6.j
    @NonNull
    public final k6.c b(@NonNull k6.g gVar) {
        return this.f32167b.b(gVar);
    }
}
