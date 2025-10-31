package h7;

import androidx.annotation.NonNull;

/* compiled from: MultiClassKey.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public Class<?> f15613a;

    /* renamed from: b, reason: collision with root package name */
    public Class<?> f15614b;

    /* renamed from: c, reason: collision with root package name */
    public Class<?> f15615c;

    public i() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f15613a.equals(iVar.f15613a) && this.f15614b.equals(iVar.f15614b) && k.a(this.f15615c, iVar.f15615c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (this.f15614b.hashCode() + (this.f15613a.hashCode() * 31)) * 31;
        Class<?> cls = this.f15615c;
        if (cls != null) {
            i10 = cls.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f15613a + ", second=" + this.f15614b + '}';
    }

    public i(@NonNull Class<?> cls, @NonNull Class<?> cls2, Class<?> cls3) {
        this.f15613a = cls;
        this.f15614b = cls2;
        this.f15615c = cls3;
    }
}
