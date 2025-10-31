package s6;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import r6.g;
import r6.o;
import r6.p;
import r6.s;

/* compiled from: HttpUriLoader.java */
/* loaded from: classes.dex */
public final class b implements o<Uri, InputStream> {

    /* renamed from: b, reason: collision with root package name */
    public static final Set<String> f30473b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: a, reason: collision with root package name */
    public final o<g, InputStream> f30474a;

    /* compiled from: HttpUriLoader.java */
    /* loaded from: classes.dex */
    public static class a implements p<Uri, InputStream> {
        @Override // r6.p
        @NonNull
        public final o<Uri, InputStream> b(s sVar) {
            return new b(sVar.b(g.class, InputStream.class));
        }
    }

    public b(o<g, InputStream> oVar) {
        this.f30474a = oVar;
    }

    @Override // r6.o
    public final o.a<InputStream> a(@NonNull Uri uri, int i10, int i11, @NonNull k6.g gVar) {
        return this.f30474a.a(new g(uri.toString()), i10, i11, gVar);
    }

    @Override // r6.o
    public final boolean b(@NonNull Uri uri) {
        return f30473b.contains(uri.getScheme());
    }
}
