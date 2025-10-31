package r6;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import r6.n;

/* compiled from: ModelCache.java */
/* loaded from: classes.dex */
public final class m extends h7.g<n.a<Object>, Object> {
    public m() {
        super(500L);
    }

    @Override // h7.g
    public final void b(@NonNull n.a<Object> aVar, Object obj) {
        n.a<Object> aVar2 = aVar;
        aVar2.getClass();
        ArrayDeque arrayDeque = n.a.f29075d;
        synchronized (arrayDeque) {
            arrayDeque.offer(aVar2);
        }
    }
}
