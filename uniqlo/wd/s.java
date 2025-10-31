package wd;

import java.io.Serializable;

/* compiled from: Suppliers.java */
/* loaded from: classes2.dex */
public final class s<T> implements r<T>, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final r<T> f34202a;

    /* renamed from: b, reason: collision with root package name */
    public volatile transient boolean f34203b;

    /* renamed from: c, reason: collision with root package name */
    public transient T f34204c;

    public s(r<T> rVar) {
        this.f34202a = rVar;
    }

    @Override // wd.r
    public final T get() {
        if (!this.f34203b) {
            synchronized (this) {
                if (!this.f34203b) {
                    T t7 = this.f34202a.get();
                    this.f34204c = t7;
                    this.f34203b = true;
                    return t7;
                }
            }
        }
        return this.f34204c;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
        if (this.f34203b) {
            obj = "<supplier that returned " + this.f34204c + ">";
        } else {
            obj = this.f34202a;
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
