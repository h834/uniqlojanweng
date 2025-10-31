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

/* compiled from: MediaStoreImageThumbLoader.java */
/* loaded from: classes.dex */
public final class c implements o<Uri, InputStream> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f30475a;

    /* compiled from: MediaStoreImageThumbLoader.java */
    /* loaded from: classes.dex */
    public static class a implements p<Uri, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final Context f30476a;

        public a(Context context) {
            this.f30476a = context;
        }

        @Override // r6.p
        @NonNull
        public final o<Uri, InputStream> b(s sVar) {
            return new c(this.f30476a);
        }
    }

    public c(Context context) {
        this.f30475a = context.getApplicationContext();
    }

    @Override // r6.o
    public final o.a<InputStream> a(@NonNull Uri uri, int i10, int i11, @NonNull g gVar) {
        boolean z10;
        Uri uri2 = uri;
        if (i10 != Integer.MIN_VALUE && i11 != Integer.MIN_VALUE && i10 <= 512 && i11 <= 384) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            g7.d dVar = new g7.d(uri2);
            Context context = this.f30475a;
            return new o.a<>(dVar, m6.a.d(context, uri2, new a.C0308a(context.getContentResolver())));
        }
        return null;
    }

    @Override // r6.o
    public final boolean b(@NonNull Uri uri) {
        Uri uri2 = uri;
        if (nd.d.g(uri2) && !uri2.getPathSegments().contains("video")) {
            return true;
        }
        return false;
    }
}
