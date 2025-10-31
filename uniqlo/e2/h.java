package e2;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: StatsDataSource.java */
/* loaded from: classes.dex */
public final class h implements androidx.media3.datasource.a {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.media3.datasource.a f12423a;

    /* renamed from: b, reason: collision with root package name */
    public long f12424b;

    /* renamed from: c, reason: collision with root package name */
    public Uri f12425c;

    /* renamed from: d, reason: collision with root package name */
    public Map<String, List<String>> f12426d;

    public h(androidx.media3.datasource.a aVar) {
        aVar.getClass();
        this.f12423a = aVar;
        this.f12425c = Uri.EMPTY;
        this.f12426d = Collections.emptyMap();
    }

    @Override // androidx.media3.datasource.a
    public final long a(d dVar) {
        this.f12425c = dVar.f12412a;
        this.f12426d = Collections.emptyMap();
        long a10 = this.f12423a.a(dVar);
        Uri uri = getUri();
        uri.getClass();
        this.f12425c = uri;
        this.f12426d = b();
        return a10;
    }

    @Override // androidx.media3.datasource.a
    public final Map<String, List<String>> b() {
        return this.f12423a.b();
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        this.f12423a.close();
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        return this.f12423a.getUri();
    }

    @Override // androidx.media3.datasource.a
    public final void m(i iVar) {
        iVar.getClass();
        this.f12423a.m(iVar);
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        int read = this.f12423a.read(bArr, i10, i11);
        if (read != -1) {
            this.f12424b += read;
        }
        return read;
    }
}
