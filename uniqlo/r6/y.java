package r6;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import r6.o;

/* compiled from: UrlUriLoader.java */
/* loaded from: classes.dex */
public final class y<Data> implements o<Uri, Data> {

    /* renamed from: b, reason: collision with root package name */
    public static final Set<String> f29120b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: a, reason: collision with root package name */
    public final o<g, Data> f29121a;

    /* compiled from: UrlUriLoader.java */
    /* loaded from: classes.dex */
    public static class a implements p<Uri, InputStream> {
        @Override // r6.p
        @NonNull
        public final o<Uri, InputStream> b(s sVar) {
            return new y(sVar.b(g.class, InputStream.class));
        }
    }

    public y(o<g, Data> oVar) {
        this.f29121a = oVar;
    }

    @Override // r6.o
    public final o.a a(@NonNull Uri uri, int i10, int i11, @NonNull k6.g gVar) {
        return this.f29121a.a(new g(uri.toString()), i10, i11, gVar);
    }

    @Override // r6.o
    public final boolean b(@NonNull Uri uri) {
        return f29120b.contains(uri.getScheme());
    }
}
