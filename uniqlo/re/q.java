package re;

import androidx.annotation.NonNull;
import java.lang.annotation.Annotation;

/* compiled from: Qualified.java */
/* loaded from: classes2.dex */
public final class q<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Class<? extends Annotation> f29661a;

    /* renamed from: b, reason: collision with root package name */
    public final Class<T> f29662b;

    /* compiled from: Qualified.java */
    /* loaded from: classes2.dex */
    public @interface a {
    }

    public q(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f29661a = cls;
        this.f29662b = cls2;
    }

    @NonNull
    public static <T> q<T> a(Class<T> cls) {
        return new q<>(a.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        if (!this.f29662b.equals(qVar.f29662b)) {
            return false;
        }
        return this.f29661a.equals(qVar.f29661a);
    }

    public final int hashCode() {
        return this.f29661a.hashCode() + (this.f29662b.hashCode() * 31);
    }

    public final String toString() {
        Class<T> cls = this.f29662b;
        Class<? extends Annotation> cls2 = this.f29661a;
        if (cls2 == a.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
