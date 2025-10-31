package jf;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Map;

/* compiled from: FieldDescriptor.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f18016a;

    /* renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, Object> f18017b;

    public b(String str, Map<Class<?>, Object> map) {
        this.f18016a = str;
        this.f18017b = map;
    }

    @NonNull
    public static b a(@NonNull String str) {
        return new b(str, Collections.emptyMap());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f18016a.equals(bVar.f18016a) && this.f18017b.equals(bVar.f18017b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f18017b.hashCode() + (this.f18016a.hashCode() * 31);
    }

    @NonNull
    public final String toString() {
        return "FieldDescriptor{name=" + this.f18016a + ", properties=" + this.f18017b.values() + "}";
    }
}
