package androidx.media3.exoplayer.upstream;

import ac.g;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.Loader;
import d2.y;
import e2.d;
import e2.h;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import t2.j;

/* compiled from: ParsingLoadable.java */
/* loaded from: classes.dex */
public final class c<T> implements Loader.d {

    /* renamed from: a, reason: collision with root package name */
    public final long f5230a;

    /* renamed from: b, reason: collision with root package name */
    public final d f5231b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5232c;

    /* renamed from: d, reason: collision with root package name */
    public final h f5233d;

    /* renamed from: e, reason: collision with root package name */
    public final a<? extends T> f5234e;

    /* renamed from: f, reason: collision with root package name */
    public volatile T f5235f;

    /* compiled from: ParsingLoadable.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        Object a(Uri uri, e2.c cVar);
    }

    public c() {
        throw null;
    }

    public c(androidx.media3.datasource.a aVar, Uri uri, int i10, a<? extends T> aVar2) {
        Map emptyMap = Collections.emptyMap();
        g.k(uri, "The uri must be set.");
        d dVar = new d(uri, 0L, 1, null, emptyMap, 0L, -1L, null, 1, null);
        this.f5233d = new h(aVar);
        this.f5231b = dVar;
        this.f5232c = i10;
        this.f5234e = aVar2;
        this.f5230a = j.f31419b.getAndIncrement();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void a() {
        this.f5233d.f12424b = 0L;
        e2.c cVar = new e2.c(this.f5233d, this.f5231b);
        try {
            cVar.a();
            Uri uri = this.f5233d.getUri();
            uri.getClass();
            this.f5235f = (T) this.f5234e.a(uri, cVar);
            try {
                cVar.close();
            } catch (IOException unused) {
            }
        } finally {
            int i10 = y.f11361a;
            try {
                cVar.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void b() {
    }
}
