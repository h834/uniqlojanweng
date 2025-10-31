package wd;

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: Suppliers.java */
/* loaded from: classes2.dex */
public final class u<T> implements r<T>, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final T f34208a;

    public u(T t7) {
        this.f34208a = t7;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            return a7.g.I(this.f34208a, ((u) obj).f34208a);
        }
        return false;
    }

    @Override // wd.r
    public final T get() {
        return this.f34208a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f34208a});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f34208a + ")";
    }
}
