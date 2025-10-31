package re;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: LazySet.java */
/* loaded from: classes2.dex */
public final class n<T> implements fg.b<Set<T>> {

    /* renamed from: b, reason: collision with root package name */
    public volatile Set<T> f29655b = null;

    /* renamed from: a, reason: collision with root package name */
    public volatile Set<fg.b<T>> f29654a = Collections.newSetFromMap(new ConcurrentHashMap());

    public n(Collection<fg.b<T>> collection) {
        this.f29654a.addAll(collection);
    }

    @Override // fg.b
    public final Object get() {
        if (this.f29655b == null) {
            synchronized (this) {
                if (this.f29655b == null) {
                    this.f29655b = Collections.newSetFromMap(new ConcurrentHashMap());
                    synchronized (this) {
                        Iterator<fg.b<T>> it = this.f29654a.iterator();
                        while (it.hasNext()) {
                            this.f29655b.add(it.next().get());
                        }
                        this.f29654a = null;
                    }
                }
            }
        }
        return Collections.unmodifiableSet(this.f29655b);
    }
}
