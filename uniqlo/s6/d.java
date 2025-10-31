package s6;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import k6.g;
import m6.a;
import r6.o;
import r6.p;
import r6.s;
import u6.y;

/* compiled from: MediaStoreVideoThumbLoader.java */
/* loaded from: classes.dex */
public final class d implements o<Uri, InputStream> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f30477a;

    /* compiled from: MediaStoreVideoThumbLoader.java */
    /* loaded from: classes.dex */
    public static class a implements p<Uri, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final Context f30478a;

        public a(Context context) {
            this.f30478a = context;
        }

        @Override // r6.p
        @NonNull
        public final o<Uri, InputStream> b(s sVar) {
            return new d(this.f30478a);
        }
    }

    public d(Context context) {
        this.f30477a = context.getApplicationContext();
    }

    @Override // r6.o
    public final o.a<InputStream> a(@NonNull Uri uri, int i10, int i11, @NonNull g gVar) {
        boolean z10;
        Uri uri2 = uri;
        boolean z11 = true;
        if (i10 != Integer.MIN_VALUE && i11 != Integer.MIN_VALUE && i10 <= 512 && i11 <= 384) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Long l10 = (Long) gVar.c(y.f32230d);
            if (l10 == null || l10.longValue() != -1) {
                z11 = false;
            }
            if (z11) {
                g7.d dVar = new g7.d(uri2);
                Context context = this.f30477a;
                return new o.a<>(dVar, m6.a.d(context, uri2, new a.b(context.getContentResolver())));
            }
        }
        return null;
    }

    @Override // r6.o
    public final boolean b(@NonNull Uri uri) {
        Uri uri2 = uri;
        if (nd.d.g(uri2) && uri2.getPathSegments().contains("video")) {
            return true;
        }
        return false;
    }
}
