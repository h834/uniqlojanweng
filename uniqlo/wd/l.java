package wd;

import java.io.Serializable;
import java.util.List;

/* compiled from: Predicates.java */
/* loaded from: classes2.dex */
public final class l<T> implements k<T>, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final List<? extends k<? super T>> f34185a;

    public l() {
        throw null;
    }

    public l(List list) {
        this.f34185a = list;
    }

    @Override // wd.k
    public final boolean apply(T t7) {
        int i10 = 0;
        while (true) {
            List<? extends k<? super T>> list = this.f34185a;
            if (i10 < list.size()) {
                if (!list.get(i10).apply(t7)) {
                    return false;
                }
                i10++;
            } else {
                return true;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f34185a.equals(((l) obj).f34185a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f34185a.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Predicates.and(");
        boolean z10 = true;
        for (T t7 : this.f34185a) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(t7);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }
}
