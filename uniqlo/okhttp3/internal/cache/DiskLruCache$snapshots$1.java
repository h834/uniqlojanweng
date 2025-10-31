package okhttp3.internal.cache;

import java.util.Iterator;
import kotlin.Metadata;
import ns.a;
import okhttp3.internal.cache.DiskLruCache;

/* compiled from: DiskLruCache.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DiskLruCache$snapshots$1 implements Iterator<DiskLruCache.Snapshot>, a {

    /* renamed from: a, reason: collision with root package name */
    public DiskLruCache.Snapshot f26233a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        throw null;
    }

    @Override // java.util.Iterator
    public final DiskLruCache.Snapshot next() {
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f26233a == null) {
            throw new IllegalStateException("remove() before next()".toString());
        }
        try {
            throw null;
        } catch (Throwable th2) {
            this.f26233a = null;
            throw th2;
        }
    }
}
