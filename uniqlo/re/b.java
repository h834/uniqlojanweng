package re;

import java.util.Set;

/* compiled from: ComponentContainer.java */
/* loaded from: classes2.dex */
public interface b {
    default <T> T a(Class<T> cls) {
        return (T) c(q.a(cls));
    }

    <T> fg.b<Set<T>> b(q<T> qVar);

    default <T> T c(q<T> qVar) {
        fg.b<T> f10 = f(qVar);
        if (f10 == null) {
            return null;
        }
        return f10.get();
    }

    <T> fg.a<T> d(q<T> qVar);

    default <T> fg.b<T> e(Class<T> cls) {
        return f(q.a(cls));
    }

    <T> fg.b<T> f(q<T> qVar);

    default <T> Set<T> g(q<T> qVar) {
        return b(qVar).get();
    }

    default <T> fg.a<T> h(Class<T> cls) {
        return d(q.a(cls));
    }
}
