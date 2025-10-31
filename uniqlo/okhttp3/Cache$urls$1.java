package okhttp3;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ns.a;

/* compiled from: Cache.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Cache$urls$1 implements Iterator<String>, a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f25927a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        this.f25927a = false;
        throw null;
    }

    @Override // java.util.Iterator
    public final String next() {
        hasNext();
        Intrinsics.c(null);
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f25927a) {
            throw new IllegalStateException("remove() before next()".toString());
        }
        throw null;
    }
}
