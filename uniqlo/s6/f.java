package s6;

import androidx.annotation.NonNull;
import java.io.InputStream;
import java.net.URL;
import r6.g;
import r6.o;
import r6.p;
import r6.s;

/* compiled from: UrlLoader.java */
/* loaded from: classes.dex */
public final class f implements o<URL, InputStream> {

    /* renamed from: a, reason: collision with root package name */
    public final o<g, InputStream> f30496a;

    /* compiled from: UrlLoader.java */
    /* loaded from: classes.dex */
    public static class a implements p<URL, InputStream> {
        @Override // r6.p
        @NonNull
        public final o<URL, InputStream> b(s sVar) {
            return new f(sVar.b(g.class, InputStream.class));
        }
    }

    public f(o<g, InputStream> oVar) {
        this.f30496a = oVar;
    }

    @Override // r6.o
    public final o.a<InputStream> a(@NonNull URL url, int i10, int i11, @NonNull k6.g gVar) {
        return this.f30496a.a(new g(url), i10, i11, gVar);
    }

    @Override // r6.o
    public final /* bridge */ /* synthetic */ boolean b(@NonNull URL url) {
        return true;
    }
}
