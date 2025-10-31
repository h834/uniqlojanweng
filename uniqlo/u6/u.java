package u6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;

/* compiled from: ResourceBitmapDecoder.java */
/* loaded from: classes.dex */
public final class u implements k6.i<Uri, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public final w6.e f32219a;

    /* renamed from: b, reason: collision with root package name */
    public final o6.d f32220b;

    public u(w6.e eVar, o6.d dVar) {
        this.f32219a = eVar;
        this.f32220b = dVar;
    }

    @Override // k6.i
    public final boolean a(@NonNull Uri uri, @NonNull k6.g gVar) {
        return "android.resource".equals(uri.getScheme());
    }

    @Override // k6.i
    public final n6.v<Bitmap> b(@NonNull Uri uri, int i10, int i11, @NonNull k6.g gVar) {
        n6.v c10 = this.f32219a.c(uri);
        if (c10 == null) {
            return null;
        }
        return l.a(this.f32220b, (Drawable) ((w6.b) c10).get(), i10, i11);
    }
}
