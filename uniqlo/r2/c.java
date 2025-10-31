package r2;

import a2.o;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.c;
import java.util.List;
import r2.b;

/* compiled from: FilteringManifestParser.java */
/* loaded from: classes.dex */
public final class c<T extends b<T>> implements c.a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final c.a<? extends T> f28966a;

    /* renamed from: b, reason: collision with root package name */
    public final List<o> f28967b;

    public c(c.a<? extends T> aVar, List<o> list) {
        this.f28966a = aVar;
        this.f28967b = list;
    }

    @Override // androidx.media3.exoplayer.upstream.c.a
    public final Object a(Uri uri, e2.c cVar) {
        b bVar = (b) this.f28966a.a(uri, cVar);
        List<o> list = this.f28967b;
        if (list != null && !list.isEmpty()) {
            return (b) bVar.a(list);
        }
        return bVar;
    }
}
