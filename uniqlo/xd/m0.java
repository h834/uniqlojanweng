package xd;

import java.util.Comparator;

/* compiled from: Ordering.java */
/* loaded from: classes2.dex */
public abstract class m0<T> implements Comparator<T> {
    public <S extends T> m0<S> a() {
        return new r0(this);
    }

    @Override // java.util.Comparator
    public abstract int compare(T t7, T t10);
}
